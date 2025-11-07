package org.apache.dubbo.metrics.dashboard.model;

import java.util.List;

/**
 * Service Method Model
 */
public class ServiceMethod {
    private String methodName;
    private List<ServiceParameter> parameters;
    private ServiceParameter returnType;
    private String description;

    // Getters and Setters
    public String getMethodName() {
        return methodName;
    }

    public void setMethodName(String methodName) {
        this.methodName = methodName;
    }

    public List<ServiceParameter> getParameters() {
        return parameters;
    }

    public void setParameters(List<ServiceParameter> parameters) {
        this.parameters = parameters;
    }

    public ServiceParameter getReturnType() {
        return returnType;
    }

    public void setReturnType(ServiceParameter returnType) {
        this.returnType = returnType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
