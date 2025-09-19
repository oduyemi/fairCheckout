package com.paysure.middlewarecheckout.logic.dto.isw;

public class IswHookDto {
    private String event;
    private String uuid;
    private long timestamp;
    private TransactionStatusDtoAlt data;

    public String getEvent() {
        return event;
    }

    public void setEvent(String event) {
        this.event = event;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public TransactionStatusDtoAlt getData() {
        return data;
    }

    public void setData(TransactionStatusDtoAlt data) {
        this.data = data;
    }

    @Override
    public String toString() {
        return "IswHookDto{" +
                "event='" + event + '\'' +
                ", uuid='" + uuid + '\'' +
                ", timestamp=" + timestamp +
                ", data=" + data +
                '}';
    }
}
