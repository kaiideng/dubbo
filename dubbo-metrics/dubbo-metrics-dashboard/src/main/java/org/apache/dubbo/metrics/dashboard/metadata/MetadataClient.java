package org.apache.dubbo.metrics.dashboard.metadata;

import org.apache.dubbo.metadata.MetadataService;
import org.apache.dubbo.metadata.OpenAPIInfo;
import org.apache.dubbo.metadata.OpenAPIRequest;
import org.apache.dubbo.rpc.Invoker;
import org.apache.dubbo.rpc.Protocol;
import org.apache.dubbo.rpc.ProxyFactory;
import org.apache.dubbo.rpc.model.ApplicationModel;
import org.apache.dubbo.rpc.model.ScopeModel;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * Metadata Service Client
 */
@Component
public class MetadataClient {
    private final ScopeModel scopeModel = ApplicationModel.defaultModel();
    private final Protocol protocol = scopeModel.getExtensionLoader(Protocol.class).getDefaultExtension();
    private final ProxyFactory proxyFactory = scopeModel.getExtensionLoader(ProxyFactory.class).getDefaultExtension();

    /**
     * Get service definition from MetadataService
     */
    public String getServiceDefinition(String serviceUrl, String serviceKey) {
        try {
            Invoker<MetadataService> invoker = protocol.refer(MetadataService.class, serviceUrl);
            MetadataService metadataService = proxyFactory.getProxy(invoker);
            return metadataService.getServiceDefinition(serviceKey);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Get OpenAPI info from MetadataService
     */
    public OpenAPIInfo getOpenAPIInfo(String serviceUrl, OpenAPIRequest request) {
        try {
            Invoker<MetadataService> invoker = protocol.refer(MetadataService.class, serviceUrl);
            MetadataService metadataService = proxyFactory.getProxy(invoker);
            return metadataService.getOpenAPIInfo(request);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Parse service definition to ServiceInterface model
     */
    public Map<String, Object> parseServiceDefinition(String serviceDefinition) {
        // TODO: Implement service definition parsing
        // The service definition is usually in JSON or other format
        // Need to parse it to ServiceInterface model
        return null;
    }
}
