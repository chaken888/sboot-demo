package com.chaken.hazelcast;

import com.hazelcast.config.Config;
import com.hazelcast.core.Hazelcast;
import com.hazelcast.core.HazelcastInstance;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author he.chen@hand-china.com  2025/7/20 16:41
 */
//@Configuration
public class HazelcastConfig {
    @Bean
    public HazelcastInstance hazelcastInstance() {
        Config cfg = new Config();
        cfg.setClusterName("hazelcast-cluster");
        return Hazelcast.newHazelcastInstance(cfg);
    }
}
