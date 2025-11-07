package org.apache.dubbo.metrics.dashboard.registry;

import org.apache.curator.framework.CuratorFramework;
import org.apache.curator.framework.CuratorFrameworkFactory;
import org.apache.curator.retry.ExponentialBackoffRetry;
import org.apache.zookeeper.data.Stat;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import java.util.List;

/**
 * Registry Client for Zookeeper
 */
@Component
public class RegistryClient {
    @Value("${zookeeper.address}")
    private String zookeeperAddress;

    private CuratorFramework client;

    @PostConstruct
    public void init() {
        client = CuratorFrameworkFactory.newClient(
                zookeeperAddress,
                new ExponentialBackoffRetry(1000, 3));
        client.start();
    }

    @PreDestroy
    public void destroy() {
        if (client != null) {
            client.close();
        }
    }

    /**
     * Get all registered applications
     */
    public List<String> getApplications() throws Exception {
        String path = "/dubbo/config";
        Stat stat = client.checkExists().forPath(path);
        if (stat != null) {
            return client.getChildren().forPath(path);
        }
        return null;
    }

    /**
     * Get all registered services for an application
     */
    public List<String> getServices(String applicationName) throws Exception {
        String path = "/dubbo/config/" + applicationName;
        Stat stat = client.checkExists().forPath(path);
        if (stat != null) {
            return client.getChildren().forPath(path);
        }
        return null;
    }

    /**
     * Get service providers
     */
    public List<String> getProviders(String serviceName) throws Exception {
        String path = "/dubbo/" + serviceName + "/providers";
        Stat stat = client.checkExists().forPath(path);
        if (stat != null) {
            return client.getChildren().forPath(path);
        }
        return null;
    }

    /**
     * Get service consumers
     */
    public List<String> getConsumers(String serviceName) throws Exception {
        String path = "/dubbo/" + serviceName + "/consumers";
        Stat stat = client.checkExists().forPath(path);
        if (stat != null) {
            return client.getChildren().forPath(path);
        }
        return null;
    }
}
