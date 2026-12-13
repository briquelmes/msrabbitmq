package cl.duoc.cdy2204.msrabbitmq.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.cdy2204.msrabbitmq.service.ProducirMensajeService;

@RestController
@RequestMapping("/api")
public class MensajeController {

	private final ProducirMensajeService producirMensajeService;

	public MensajeController(ProducirMensajeService mensajeService) {

		this.producirMensajeService = mensajeService;
	}

	@PostMapping("/mensajes")
	public ResponseEntity<String> enviar(@RequestBody String mensaje) {

		producirMensajeService.enviarMensaje(mensaje);
		return ResponseEntity.ok("Mensaje enviado: " + mensaje);
	}
}
