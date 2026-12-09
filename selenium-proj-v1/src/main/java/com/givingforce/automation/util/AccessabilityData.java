package com.givingforce.automation.util;

public class AccessabilityData {
    private int srNo;
    private String rule;
    private String url;
    private String element;
    private String image_path;
    private String pageUrl;
    private String type;

    public AccessabilityData(int srNo, String type, String rule, String url, String element, String image_path,
            String pageUrl) {
        this.srNo = srNo;
        this.type = type;
        this.rule = rule;
        this.url = url;
        this.element = element;
        this.image_path = image_path;
        this.pageUrl = pageUrl;
    }

    public int getSrNo() {
        return srNo;
    }

    public void setSrNo(int srNo) {
        this.srNo = srNo;
    }

    public String getImage_path() {
        return image_path;
    }

    public void setImage_path(String image_path) {
        this.image_path = image_path;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getRule() {
        return rule;
    }

    public void setRule(String rule) {
        this.rule = rule;
    }

    public String getPageUrl() {
        return pageUrl;
    }

    public void setPageUrl(String pageUrl) {
        this.pageUrl = pageUrl;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getElement() {
        return element;
    }

    public void setElement(String element) {
        this.element = element;
    }

}
