package com.chaken.hazelcast;

import java.util.Map;

import com.hazelcast.client.HazelcastClient;
import com.hazelcast.client.config.ClientConfig;
import com.hazelcast.core.HazelcastInstance;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author he.chen@hand-china.com  2025/7/20 16:37
 */
public class LargeDataTest {
    public static final Logger logger = LoggerFactory.getLogger(LargeDataTest.class);
    public static final int COUNT = 100000;

    public static void main(String[] args) {
        ClientConfig clientConfig = new ClientConfig();
        clientConfig.setClusterName("hazelcast-cluster");
        HazelcastInstance instance = HazelcastClient.newHazelcastClient(clientConfig);
        Map<Integer, String> clusterMap = instance.getMap("map");
        logger.info("总数：{}", clusterMap.size());
        /*int k = 0;
        for (int i = 0; i < COUNT; i++) {
            clusterMap.put(i, i + "");
            int j = i / 10000;
            if (j > 0 && j > k) {
                k = j;
                logger.info("已插入数据 {} 万条。", k);
            }
        }
        instance.shutdown();*/
    }
}
