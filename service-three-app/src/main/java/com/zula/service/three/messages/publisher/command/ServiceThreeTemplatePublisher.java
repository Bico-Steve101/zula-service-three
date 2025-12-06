package com.zula.service.three.messages.publisher.command;

import com.zula.service.three.messages.command.ServiceThreeTemplateCommand;
import com.zula.queue.core.CommandPublisher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Example publisher to mirror the admin-side publishing pattern.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ServiceThreeTemplatePublisher {

    private final CommandPublisher commandPublisher;

    public void publish(ServiceThreeTemplateCommand command) {
        log.info("Publishing template command for service-three with sampleField={}", command.getSampleField());
        commandPublisher.sendCommand(command);
    }
}
