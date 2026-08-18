package io.github.resmq.core.config;

/**
 * <Simple topic grouping parameter>
 *
 * @author zhanglin
 */
public class ResMqConfigurationProperties {

    /** Message subject, required */
    private String topic;
    /** Consumer group, when using @ResMqListener (to receive messages), required */
    private String group;
    /** Maximum number of retries when consumption fails, 0 means no retry */
    private int maxRetryCount = 0;
    /** Delay between retries in milliseconds, 0 means no delay */
    private long retryDelay = 0;

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getGroup() {
        return group;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public int getMaxRetryCount() {
        return maxRetryCount;
    }

    public void setMaxRetryCount(int maxRetryCount) {
        this.maxRetryCount = maxRetryCount;
    }

    public long getRetryDelay() {
        return retryDelay;
    }

    public void setRetryDelay(long retryDelay) {
        this.retryDelay = retryDelay;
    }
}
