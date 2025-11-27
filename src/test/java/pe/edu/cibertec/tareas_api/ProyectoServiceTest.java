
package pe.edu.cibertec.tareas_api;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.*;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import pe.edu.cibertec.tareas_api.model.Proyecto;
import pe.edu.cibertec.tareas_api.model.Usuario;
import pe.edu.cibertec.tareas_api.repository.ProyectoRepository;
import pe.edu.cibertec.tareas_api.repository.UsuarioRepository;
import pe.edu.cibertec.tareas_api.service.ProyectoService;

public class ProyectoServiceTest {

    @Mock
    private ProyectoRepository proyectoRepository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private ProyectoService proyectoService;

    public ProyectoServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void listarTodos() {
        Proyecto p = new Proyecto();
        p.setId(1L);
        when(proyectoRepository.findAll()).thenReturn(List.of(p));

        List<Proyecto> res = proyectoService.listarTodos();

        assertNotNull(res);
        assertEquals(1, res.size());
    }

    @Test
    public void buscarPorId_Exitoso() {
        Proyecto p = new Proyecto();
        p.setId(1L);
        p.setNombre("Sistema de Pedidos");
        when(proyectoRepository.findById(1L)).thenReturn(Optional.of(p));

        Optional<Proyecto> res = proyectoService.buscarPorId(1L);

        assertTrue(res.isPresent());
        assertEquals("Sistema de Pedidos", res.get().getNombre());
    }

    @Test
    public void crear_Exitoso() {
        Usuario u = new Usuario();
        u.setId(1L);
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(u));

        Proyecto p = new Proyecto();
        p.setNombre("Nuevo Proyecto");
        when(proyectoRepository.save(any(Proyecto.class))).thenReturn(p);

        Proyecto res = proyectoService.crear(1L, p);

        assertNotNull(res);
    }

    @Test
    public void crear_FechaInvalida() {
        Usuario u = new Usuario();
        u.setId(1L);
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(u));

        Proyecto p = new Proyecto();
        p.setFechaInicio(LocalDate.of(2025,3,1));
        p.setFechaFin(LocalDate.of(2025,1,1));

        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            proyectoService.crear(1L, p);
        });
    }
}
