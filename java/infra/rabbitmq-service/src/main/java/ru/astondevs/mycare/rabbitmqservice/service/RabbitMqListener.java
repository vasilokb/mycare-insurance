package ru.astondevs.mycare.rabbitmqservice.service;

import static ru.astondevs.mycare.rabbitmqservice.util.RabbitMqConst.ACK_QUEUE_NAME;
import static ru.astondevs.mycare.rabbitmqservice.util.RabbitMqConst.DEFAULT_QUEUE_NAME;
import static ru.astondevs.mycare.rabbitmqservice.util.RabbitMqConst.FANOUT_QUEUE_ONE;
import static ru.astondevs.mycare.rabbitmqservice.util.RabbitMqConst.FANOUT_QUEUE_TWO;
import static ru.astondevs.mycare.rabbitmqservice.util.RabbitMqConst.TOPIC_QUEUE_ONE;
import static ru.astondevs.mycare.rabbitmqservice.util.RabbitMqConst.TOPIC_QUEUE_TWO;

import com.rabbitmq.client.Channel;
import java.io.IOException;
import java.time.LocalDateTime;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class RabbitMqListener {
    //simple routing
    @RabbitListener(queues = DEFAULT_QUEUE_NAME)
    public void listenDefaultQueue(String message) {
        System.out.println(LocalDateTime.now() + " Yay! Received a message: " +
                           message + " (Queue: " + DEFAULT_QUEUE_NAME + ")");
    }

    //acknowledgements
    @RabbitListener(queues = ACK_QUEUE_NAME)
    public void listenAckQueue(Message message, Channel channel) throws IOException {
        String body = new String(message.getBody());

        try{
            System.out.println(LocalDateTime.now() + " Yay! Received a message: " + body +
                               " (Queue: " + ACK_QUEUE_NAME + ")");
            System.out.println(LocalDateTime.now() +  " Processing...");

            if(body.equals("reject")) {
              throw new Exception();
            }

            Thread.sleep(7000); //busy work

            channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
            System.out.println(LocalDateTime.now() +  " Message acknowledged");
        }catch (Exception e){
            channel.basicNack(message.getMessageProperties().getDeliveryTag(), false,false);
            System.out.println(LocalDateTime.now() + " Message rejected");
        }
    }

    //fanout exchange
    @RabbitListener(queues = FANOUT_QUEUE_ONE)
    public void listenFanoutQueueOne(Message message){
        printMessage(message);
    }
    @RabbitListener(queues = FANOUT_QUEUE_TWO)
    public void listenFanoutQueueTwo(Message message){
        printMessage(message);
    }

    //topic exchange
    @RabbitListener(queues = TOPIC_QUEUE_ONE)
    public void listenTopicQueueOne(Message message){
        printMessage(message);
    }
    @RabbitListener(queues = TOPIC_QUEUE_TWO)
    public void listenTopicQueueTwo(Message message){
        printMessage(message);
    }

    //util
    private void printMessage(Message message){
        System.out.println(LocalDateTime.now() + " Message received: " + message);
    }
}
