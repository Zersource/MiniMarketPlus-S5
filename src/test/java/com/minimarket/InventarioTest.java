package com.minimarket;

import com.minimarket.entity.Inventario;
import com.minimarket.entity.Producto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Pruebas unitarias para la entidad Inventario.
 * Usa Mockito para simular la dependencia Producto,
 * aislando la logica de validacion del movimiento de inventario.
 */
@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
class InventarioTest {

    @Mock
    private Producto productoMock;

    private Inventario inventario;

    @BeforeEach
    void setUp() {
        // Configuramos el comportamiento del mock de Producto
        when(productoMock.getId()).thenReturn(2L);
        when(productoMock.getNombre()).thenReturn("Arroz Grado 1");
        when(productoMock.getStock()).thenReturn(50);

        // Instanciamos el Inventario con el mock de Producto
        inventario = new Inventario();
        inventario.setId(1L);
        inventario.setProducto(productoMock);
        inventario.setCantidad(20);
        inventario.setTipoMovimiento("Entrada");
        inventario.setFechaMovimiento(new Date());
    }

    /**
     * Prueba 1: Informacion de movimiento no nula ni vacia.
     * Valida que tipoMovimiento y cantidad del inventario
     * no sean nulos ni vacios, y que la cantidad sea mayor a cero.
     */
    @Test
    void testCamposMovimiento_NoSonNulosNiVacios() {
        String tipoMovimiento = inventario.getTipoMovimiento();
        Integer cantidad      = inventario.getCantidad();

        assertNotNull(tipoMovimiento,
            "El tipoMovimiento no debe ser nulo");

        assertFalse(tipoMovimiento.isBlank(),
            "El tipoMovimiento no debe estar vacio");

        assertNotNull(cantidad,
            "La cantidad no debe ser nula");

        assertTrue(cantidad > 0,
            "La cantidad debe ser mayor a cero");
    }

    /**
     * Prueba 2: Tipo de movimiento valido.
     * Valida que el tipoMovimiento sea exactamente "Entrada" o "Salida",
     * que son los unicos valores aceptados por el sistema.
     */
    @Test
    void testTipoMovimiento_EsValido() {
        String tipo = inventario.getTipoMovimiento();

        assertTrue(
            tipo.equals("Entrada") || tipo.equals("Salida"),
            "El tipoMovimiento debe ser 'Entrada' o 'Salida', valor actual: " + tipo
        );
    }

    /**
     * Prueba 3: Relacion Producto-Inventario correcta.
     * Valida que el producto simulado asociado al inventario
     * no sea nulo y tenga los datos esperados.
     */
    @Test
    void testProductoAsociadoAlInventario_EsCorrecto() {
        Producto productoDelInventario = inventario.getProducto();

        assertNotNull(productoDelInventario,
            "El producto asociado al inventario no debe ser nulo");

        assertEquals(2L, productoDelInventario.getId(),
            "El ID del producto no coincide con el esperado");

        assertEquals("Arroz Grado 1", productoDelInventario.getNombre(),
            "El nombre del producto no coincide con el esperado");

        verify(productoMock, times(1)).getId();
        verify(productoMock, times(1)).getNombre();
    }

    /**
     * Prueba 4: Movimiento de tipo Salida es valido.
     * Valida el comportamiento cuando el tipoMovimiento
     * se cambia a "Salida" con una cantidad positiva.
     */
    @Test
    void testMovimientoSalida_EsValido() {
        inventario.setTipoMovimiento("Salida");
        inventario.setCantidad(5);

        assertEquals("Salida", inventario.getTipoMovimiento(),
            "El tipoMovimiento debe ser 'Salida'");

        assertNotNull(inventario.getCantidad(),
            "La cantidad en movimiento de Salida no debe ser nula");

        assertTrue(inventario.getCantidad() > 0,
            "La cantidad en movimiento de Salida debe ser mayor a cero");
    }
}