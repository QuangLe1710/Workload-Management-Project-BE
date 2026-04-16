package com.cx.workload.scheduler;

import com.cx.workload.mapper.MasterSettingMapper;
import com.cx.workload.service.JiraTaskCrawlService;
import com.cx.workload.utils.constants.MasterSettingConstants;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.SchedulingConfigurer;
import org.springframework.scheduling.config.ScheduledTaskRegistrar;
import org.springframework.scheduling.support.CronTrigger;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

@Service
@Slf4j
@RequiredArgsConstructor
public class CrawlJiraTasksScheduler implements SchedulingConfigurer {

    private static final String DEFAULT_TIME = "23:00:00";
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    private final JiraTaskCrawlService jiraTaskCrawlService;
    private final MasterSettingMapper masterSettingMapper;

    @EventListener(ApplicationReadyEvent.class)
    public void runOnStartup() {
        log.info("Crawling Jira tasks on application startup");
        jiraTaskCrawlService.executeCrawling();
    }

    @Override
    public void configureTasks(ScheduledTaskRegistrar taskRegistrar) {
        taskRegistrar.addTriggerTask(
                () -> {
                    log.info("Crawling Jira tasks at scheduled time");
                    jiraTaskCrawlService.executeCrawling();
                },
                triggerContext -> {
                    String cron = buildCronFromMasterSetting();
                    log.info("Next Jira crawl scheduled with cron: {}", cron);
                    return new CronTrigger(cron).nextExecution(triggerContext);
                }
        );
    }

    private String buildCronFromMasterSetting() {
        String rawValue = DEFAULT_TIME;
        try {
            var settings = masterSettingMapper.findByGroupCode(
                    MasterSettingConstants.GroupCode.JIRA_CONFIG,
                    MasterSettingConstants.Code.DEFAULT_CRAWL_JIRA_TIME
            );

            if (settings != null && !settings.isEmpty()) {
                rawValue = settings.getFirst().getValue().trim() + ":00";
            } else {
                log.warn("Master setting '{}' not found in group '{}', falling back to default time {}",
                        MasterSettingConstants.Code.DEFAULT_CRAWL_JIRA_TIME,
                        MasterSettingConstants.GroupCode.JIRA_CONFIG, DEFAULT_TIME);
            }

            LocalTime time = LocalTime.parse(rawValue, TIME_FORMATTER);
            return buildCron(time.getHour(), time.getMinute(), time.getSecond());

        } catch (DateTimeParseException e) {
            log.warn("Master setting '{}' has invalid time format '{}' (expected HH:mm:ss), falling back to default {}",
                    MasterSettingConstants.Code.DEFAULT_CRAWL_JIRA_TIME, rawValue, DEFAULT_TIME);
            LocalTime fallback = LocalTime.parse(DEFAULT_TIME, TIME_FORMATTER);
            return buildCron(fallback.getHour(), fallback.getMinute(), fallback.getSecond());
        }
    }

    private String buildCron(int hour, int minute, int second) {
        return String.format("%d %d %d * * *", second, minute, hour);
    }
}
