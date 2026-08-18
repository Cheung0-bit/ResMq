package io.github.resmq.core.annotation;

import java.lang.annotation.*;

/**
 * Message Listening
 */
@Target(value = {ElementType.METHOD})
@Retention(value = RetentionPolicy.RUNTIME)
@Documented
public @interface ResMqListener {
    /** message service name */
    String name() default "";
    /** set the number of consumers */
    int concurrentConsumers() default 1;
    /** topic */
    String topic() default "";
    /** group of consumption */
    String group() default "";
    /** set the maximum number of retries when consumption fails, 0 means no retry */
    int maxRetryCount() default 0;
    /** set the delay between retries in milliseconds, 0 means no delay */
    long retryDelay() default 0;
}
