package com.chaken.config;

import java.util.Arrays;

import com.chaken.constant.BaseConstants;
import org.apache.http.HttpHost;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.UsernamePasswordCredentials;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.dromara.easyes.common.property.EasyEsDynamicProperties;
import org.dromara.easyes.common.property.EasyEsProperties;
import org.dromara.easyes.spring.config.EasyEsConfiguration;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RestClientBuilder;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.search.builder.SearchSourceBuilder;
import org.elasticsearch.search.internal.SearchContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.AutoConfigureBefore;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * ElasticSearch 配置
 *
 * @author 12686
 */
@ConditionalOnClass(value = {RestHighLevelClient.class, SearchSourceBuilder.class, SearchContext.class})
@Configuration
/*@AutoConfigureBefore(EasyEsConfiguration.class)*/
public class ElasticSearchConfig {

    private static final Logger logger = LoggerFactory.getLogger(ElasticSearchConfig.class);

    /**
     * springboot注入elasticSearch配置
     */
    @Bean
    public RestHighLevelClient ESClient(ElasticSearchProperties elasticSearchProperties) {
        RestClientBuilder builder;
        logger.info("elastic config use single node mode");
        HttpHost host = new HttpHost(
                elasticSearchProperties.getHost(),
                elasticSearchProperties.getPort(),
                elasticSearchProperties.getScheme()
        );
        builder = RestClient.builder(host);

        return new RestHighLevelClient(builder);
    }

    @Bean
    public EasyEsProperties easyEsProperties(ElasticSearchProperties elasticSearchProperties) {
        EasyEsProperties easyEsProperties = new EasyEsProperties();
        easyEsProperties.setBanner(false);
        easyEsProperties.setSchema(elasticSearchProperties.getScheme());
        if(elasticSearchProperties.getHost().contains(BaseConstants.Symbol.COMMA)) {
            easyEsProperties.setAddress(elasticSearchProperties.getHost());
        }else {
            easyEsProperties.setAddress(elasticSearchProperties.getHost() + ":" + elasticSearchProperties.getPort());
        }
        easyEsProperties.setUsername(elasticSearchProperties.getUsername());
        easyEsProperties.setPassword(elasticSearchProperties.getPassword());
        return easyEsProperties;
    }

    @Bean
    public EasyEsDynamicProperties easyEsDynamicProperties() {
        return new EasyEsDynamicProperties();
    }
}
