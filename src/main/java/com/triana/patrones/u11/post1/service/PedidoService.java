package com.triana.patrones.u11.post1.service;

import java.util.Arrays;

import org.springframework.stereotype.Service;

import com.triana.patrones.u11.post1.model.CodigoDescuento;
import com.triana.patrones.u11.post1.model.DatosCliente;
import com.triana.patrones.u11.post1.model.LineaPedido;
import com.triana.patrones.u11.post1.model.Pedido;
import com.triana.patrones.u11.post1.repository.PedidoRepository;

@Service
public class PedidoService {

    private final PedidoRepository repo;
    private final NotificacionService notificacion;

    public PedidoService(PedidoRepository repo,
                         NotificacionService notificacion) {
        this.repo = repo;
        this.notificacion = notificacion;
    }

    public String procesarPedido(DatosCliente cliente,
                                 LineaPedido[] lineas,
                                 String metodoPago,
                                 boolean esUrgente,
                                 CodigoDescuento descuento) {

        double total = calcularTotal(lineas);

        double totalConDescuento =
                aplicarDescuento(total, descuento);

        notificacion.notificarPedido(cliente, esUrgente);

        Pedido pedido =
                new Pedido(cliente.getNombre(),
                           totalConDescuento);

        return "OK_" + repo.save(pedido).getId();
    }

    private double calcularTotal(LineaPedido[] lineas) {

        return Arrays.stream(lineas)
                .mapToDouble(l ->
                        l.getPrecioUnitario()
                        * l.getCantidad())
                .sum();
    }

    private double aplicarDescuento(double total,
                                    CodigoDescuento d) {

        return d != null
                ? total * (1 - d.getPorcentaje())
                : total;
    }
}