package com.zula.service.three.messages.handlers.commands;

import com.zula.service.three.messages.command.ServiceThreeTemplateCommand;
import com.zula.queue.core.BaseCommandHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Template handler showing how to connect the generated command to your business logic.
 */
@Slf4j
@Component
public class ServiceThreeTemplateHandler extends BaseCommandHandler<ServiceThreeTemplateCommand> {

    @Override
    public void processMessage(ServiceThreeTemplateCommand command) {
        log.info("Handling template command for service-three: {}", command);
        // TODO: add your domain logic here
    }
}
