package com.triana.patrones.u11.post1.service;

import org.springframework.stereotype.Service;
import com.triana.patrones.u11.post1.model.DatosCliente;

@Service
public class NotificacionService {
    public void notificarPedido(DatosCliente cliente, boolean urgente) {
        System.out.println("Enviando email a: " + cliente.getEmail());
        System.out.println("Pedido urgente: " + urgente);
    }
}
