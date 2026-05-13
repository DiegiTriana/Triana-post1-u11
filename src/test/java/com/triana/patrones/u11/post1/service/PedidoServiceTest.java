package com.triana.patrones.u11.post1.service;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.triana.patrones.u11.post1.model.CodigoDescuento;
import com.triana.patrones.u11.post1.model.DatosCliente;
import com.triana.patrones.u11.post1.model.Direccion;
import com.triana.patrones.u11.post1.model.LineaPedido;
import com.triana.patrones.u11.post1.model.Pedido;
import com.triana.patrones.u11.post1.repository.PedidoRepository;

@ExtendWith(MockitoExtension.class)
class PedidoServiceTest {

    @Mock
    private PedidoRepository repo;

    @Mock
    private NotificacionService notificacion;

    @InjectMocks
    private PedidoService service;

    @Test
    void testProcesarPedido() {
        Direccion dir = new Direccion("Calle 1", "Ciudad", "12345");
        DatosCliente cliente = new DatosCliente("Juan", "juan@test.com", "555-1234", dir);
        LineaPedido lp = new LineaPedido(1L, 100.0, 2);
        
        Pedido mockPedido = new Pedido("Juan", 200.0);
        when(repo.save(any(Pedido.class))).thenReturn(mockPedido);
        
        String result = service.procesarPedido(cliente, new LineaPedido[]{lp}, "TARJETA", true, null);
        
        assertTrue(result.startsWith("OK_"));
        verify(notificacion).notificarPedido(cliente, true);
    }
}