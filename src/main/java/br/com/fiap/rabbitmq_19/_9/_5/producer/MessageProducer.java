package br.com.fiap.rabbitmq_19._9._5.producer;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class MessageProducer {
    private static final Logger log = LoggerFactory.getLogger(MessageProducer.class);

    private final RabbitTemplate rabbitTemplate;
    private final String exchangeName;
    private final String routingKey;

    public MessageProducer(RabbitTemplate rabbitTemplate,
                           @Value("${app.rabbitmq.exchange}") String exchangeName,
                           @Value("${app.rabbitmq.routingKey}") String routingKey){
    this.exchangeName = exchangeName;
    this.rabbitTemplate= rabbitTemplate;
    this.routingKey= routingKey;
}

    public void sendMessage(String message){
    log.info("Enviando mensagem: '{}' para exchange '{}' com routing Key '{}'",
            rabbitTemplate,exchangeName,routingKey);

    rabbitTemplate.convertAndSend(exchangeName,routingKey,message);
    log.info("mensagem Enviada");
    }


}
