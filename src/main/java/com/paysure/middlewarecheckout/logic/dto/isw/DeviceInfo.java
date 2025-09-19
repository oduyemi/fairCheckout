package com.paysure.middlewarecheckout.logic.dto.isw;

public class DeviceInfo {
    private String httpBrowserLanguage;
    private boolean httpBrowserJavaEnabled;
    private boolean httpBrowserJavaScriptEnabled;
    private int httpBrowserColorDepth;
    private int httpBrowserScreenHeight;
    private int httpBrowserScreenWidth;
    private String httpBrowserTimeDifference;
    private String userAgentBrowserValue;
    private String deviceChannel;

    public DeviceInfo() {
    }

    public DeviceInfo(String httpBrowserLanguage, boolean httpBrowserJavaEnabled, boolean httpBrowserJavaScriptEnabled, int httpBrowserColorDepth, int httpBrowserScreenHeight, int httpBrowserScreenWidth, String httpBrowserTimeDifference, String userAgentBrowserValue) {
        this.httpBrowserLanguage = httpBrowserLanguage;
        this.httpBrowserJavaEnabled = httpBrowserJavaEnabled;
        this.httpBrowserJavaScriptEnabled = httpBrowserJavaScriptEnabled;
        this.httpBrowserColorDepth = httpBrowserColorDepth;
        this.httpBrowserScreenHeight = httpBrowserScreenHeight;
        this.httpBrowserScreenWidth = httpBrowserScreenWidth;
        this.httpBrowserTimeDifference = httpBrowserTimeDifference;
        this.userAgentBrowserValue = userAgentBrowserValue;
        this.deviceChannel = "browser";
    }

    public String getHttpBrowserLanguage() {
        return httpBrowserLanguage;
    }

    public void setHttpBrowserLanguage(String httpBrowserLanguage) {
        this.httpBrowserLanguage = httpBrowserLanguage;
    }

    public boolean isHttpBrowserJavaEnabled() {
        return httpBrowserJavaEnabled;
    }

    public void setHttpBrowserJavaEnabled(boolean httpBrowserJavaEnabled) {
        this.httpBrowserJavaEnabled = httpBrowserJavaEnabled;
    }

    public boolean isHttpBrowserJavaScriptEnabled() {
        return httpBrowserJavaScriptEnabled;
    }

    public void setHttpBrowserJavaScriptEnabled(boolean httpBrowserJavaScriptEnabled) {
        this.httpBrowserJavaScriptEnabled = httpBrowserJavaScriptEnabled;
    }

    public int getHttpBrowserColorDepth() {
        return httpBrowserColorDepth;
    }

    public void setHttpBrowserColorDepth(int httpBrowserColorDepth) {
        this.httpBrowserColorDepth = httpBrowserColorDepth;
    }

    public int getHttpBrowserScreenHeight() {
        return httpBrowserScreenHeight;
    }

    public void setHttpBrowserScreenHeight(int httpBrowserScreenHeight) {
        this.httpBrowserScreenHeight = httpBrowserScreenHeight;
    }

    public int getHttpBrowserScreenWidth() {
        return httpBrowserScreenWidth;
    }

    public void setHttpBrowserScreenWidth(int httpBrowserScreenWidth) {
        this.httpBrowserScreenWidth = httpBrowserScreenWidth;
    }

    public String getHttpBrowserTimeDifference() {
        return httpBrowserTimeDifference;
    }

    public void setHttpBrowserTimeDifference(String httpBrowserTimeDifference) {
        this.httpBrowserTimeDifference = httpBrowserTimeDifference;
    }

    public String getUserAgentBrowserValue() {
        return userAgentBrowserValue;
    }

    public void setUserAgentBrowserValue(String userAgentBrowserValue) {
        this.userAgentBrowserValue = userAgentBrowserValue;
    }

    public String getDeviceChannel() {
        return deviceChannel;
    }

    public void setDeviceChannel(String deviceChannel) {
        this.deviceChannel = deviceChannel;
    }
}
