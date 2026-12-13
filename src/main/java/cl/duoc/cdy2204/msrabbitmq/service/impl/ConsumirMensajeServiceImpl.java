package cl.duoc.cdy2204.msrabbitmq.service.impl;

import java.io.IOException;

import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.rabbitmq.client.Channel;

import cl.duoc.cdy2204.msrabbitmq.config.RabbitMQConfig;
import cl.duoc.cdy2204.msrabbitmq.service.ConsumirMensajeService;

@Service
public class ConsumirMensajeServiceImpl implements ConsumirMensajeService {

	@RabbitListener(id = "listener-myQueue", queues = RabbitMQConfig.MAIN_QUEUE, ackMode = "MANUAL")
	@Override
	public void recibirMensajeConAckManual(Message mensaje, Channel canal) throws IOException {

		try {

			String body = new String(mensaje.getBody());
			System.out.println("Mensaje recibido: " + body);

			if (body.contains("error")) {
				throw new RuntimeException("Error forzado para probar la DLQ");
			}

			Thread.sleep(5000);

			canal.basicAck(mensaje.getMessageProperties().getDeliveryTag(), false);
			System.out.println("Acknowledge OK enviado");
		} catch (Exception e) {
			canal.basicNack(mensaje.getMessageProperties().getDeliveryTag(), false, false);
			System.out.println("Acknowledge NO OK enviado");
		}
	}
}
