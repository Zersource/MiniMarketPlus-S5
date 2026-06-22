package com.minimarket;

import com.minimarket.entity.Carrito;
import com.minimarket.entity.Producto;
import com.minimarket.entity.Usuario;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Pruebas unitarias para la entidad Carrito.
 * Usa Mockito para simular las dependencias Producto y Usuario,
 * aislando la logica de validacion del carrito.
 */
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class CarritoTest {

    @Mock
    private Producto productoMock;

    @Mock
    private Usuario usuarioMock;

    private Carrito carrito;

    @BeforeEach
    void setUp() {
        // Configuramos el comportamiento del mock de Producto
        when(productoMock.getId()).thenReturn(1L);
        when(productoMock.getNombre()).thenReturn("Leche Entera");
        when(productoMock.getStock()).thenReturn(10);

        // Configuramos el comportamiento del mock de Usuario
        when(usuarioMock.getId()).thenReturn(1L);
        when(usuarioMock.getUsername()).thenReturn("sergio.test");

        // Instanciamos el Carrito con los mocks inyectados via setters
        carrito = new Carrito();
        carrito.setId(1L);
        carrito.setUsuario(usuarioMock);
        carrito.setProducto(productoMock);
        carrito.setCantidad(3);
    }

    /**
     * Prueba 1: Disponibilidad de stock suficiente.
     * Valida que la cantidad solicitada no supera el stock disponible
     * del producto simulado con Mockito.
     */
    @Test
    void testAgregarProducto_StockSuficiente() {
        int cantidadSolicitada = carrito.getCantidad();
        int stockDisponible    = carrito.getProducto().getStock();

        assertTrue(
            cantidadSolicitada <= stockDisponible,
            "Deberia ser posible agregar al carrito cuando hay stock suficiente"
        );

        verify(productoMock, times(1)).getStock();
    }

    /**
     * Prueba 2: Disponibilidad de stock insuficiente.
     * Valida que la operacion NO es valida cuando la cantidad
     * solicitada supera el stock disponible del producto simulado.
     */
    @Test
    void testAgregarProducto_StockInsuficiente() {
        when(productoMock.getStock()).thenReturn(2);

        carrito.setCantidad(10);

        int cantidadSolicitada = carrito.getCantidad();
        int stockDisponible    = carrito.getProducto().getStock();

        assertFalse(
            cantidadSolicitada <= stockDisponible,
            "No deberia ser posible agregar al carrito mas unidades que el stock disponible"
        );

        verify(productoMock, times(1)).getStock();
    }

    /**
     * Prueba 3: Relacion Producto-Usuario.
     * Valida que el usuario asociado al carrito es el correcto,
     * usando el mock de Usuario configurado en setUp.
     */
    @Test
    void testUsuarioAsociadoAlCarrito_EsCorrecto() {
        Usuario usuarioDelCarrito = carrito.getUsuario();

        assertNotNull(usuarioDelCarrito,
            "El usuario del carrito no debe ser nulo");

        assertEquals("sergio.test", usuarioDelCarrito.getUsername(),
            "El username del usuario no coincide con el esperado");

        assertEquals(1L, usuarioDelCarrito.getId(),
            "El ID del usuario no coincide con el esperado");

        verify(usuarioMock, times(1)).getUsername();
        verify(usuarioMock, times(1)).getId();
    }

    /**
     * Prueba 4: Producto en el carrito no es nulo.
     * Valida que el producto simulado asociado al carrito
     * existe y tiene los datos correctos.
     */
    @Test
    void testProductoEnCarrito_NoEsNulo() {
        Producto productoDelCarrito = carrito.getProducto();

        assertNotNull(productoDelCarrito,
            "El producto asociado al carrito no debe ser nulo");

        assertEquals("Leche Entera", productoDelCarrito.getNombre(),
            "El nombre del producto no coincide con el esperado");

        assertEquals(1L, productoDelCarrito.getId(),
            "El ID del producto no coincide con el esperado");

        verify(productoMock, times(1)).getNombre();
        verify(productoMock, times(1)).getId();
    }
}