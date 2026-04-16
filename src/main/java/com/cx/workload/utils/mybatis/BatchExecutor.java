package com.cx.workload.utils.mybatis;

import lombok.RequiredArgsConstructor;
import org.apache.ibatis.session.ExecutorType;
import org.apache.ibatis.session.SqlSession;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.stereotype.Component;

import java.util.function.Consumer;

@Component
@RequiredArgsConstructor
public class BatchExecutor {

    private final SqlSessionTemplate batchSqlSessionTemplate;

    public <T> void executeBatch(Class<T> mapperClass, Consumer<T> consumer) {
        T mapper = batchSqlSessionTemplate.getMapper(mapperClass);
        consumer.accept(mapper);
        batchSqlSessionTemplate.flushStatements();
    }
}