package br.com.fiap.rabbitmq_19._9._5.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Value;

public class MessageConsumer {
    private static final Logger log = LoggerFactory.getLogger(MessageConsumer.class);

    @Value("${app.rabbitmq.queue}")
    private String queueName;

    @RabbitListener(queues = "${app.rabbit.queue}")
    public void receiveMessage(String message){
        log.info("Recebida mensagem da fila '{}': '{}'",
                queueName, message);

        //Aqui a gente faria o procesamento real da mensagem
        // ex: enviar um email, chamar um microserviço, etc
        try{
            Thread.sleep(100);
            log.info("Mensagem processada com sucesso");
        } catch (InterruptedException e){
            Thread.currentThread().interrupt();
            log.error("Erro ao processar mensagem");
        } catch (Exception e){
            log.error("Erro inespeardo ao processar imagem: '{}'", message);
        }
    }
}
