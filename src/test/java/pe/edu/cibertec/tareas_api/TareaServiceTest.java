
package pe.edu.cibertec.tareas_api;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import pe.edu.cibertec.tareas_api.model.Proyecto;
import pe.edu.cibertec.tareas_api.model.Tarea;
import pe.edu.cibertec.tareas_api.repository.ProyectoRepository;
import pe.edu.cibertec.tareas_api.repository.TareaRepository;
import pe.edu.cibertec.tareas_api.service.TareaService;

public class TareaServiceTest {

    @Mock
    private TareaRepository tareaRepository;

    @Mock
    private ProyectoRepository proyectoRepository;

    @InjectMocks
    private TareaService tareaService;

    public TareaServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void listarTodos() {
        Tarea t = new Tarea();
        t.setId(1L);
        when(tareaRepository.findAll()).thenReturn(List.of(t));

        List<Tarea> res = tareaService.listarTodos();

        assertNotNull(res);
        assertEquals(1, res.size());
    }

    @Test
    public void crear_Exitoso() {
        Proyecto p = new Proyecto();
        p.setId(1L);
        when(proyectoRepository.findById(1L)).thenReturn(Optional.of(p));

        Tarea t = new Tarea();
        t.setTitulo("Nueva");
        when(tareaRepository.save(any(Tarea.class))).thenReturn(t);

        Tarea res = tareaService.crear(1L, t);

        assertNotNull(res);
    }

    @Test
    public void crear_EstadoInvalido() {
        Proyecto p = new Proyecto();
        p.setId(1L);
        when(proyectoRepository.findById(1L)).thenReturn(Optional.of(p));

        Tarea t = new Tarea();
        t.setEstado("ESTADO_INVALIDO");

        RuntimeException ex = assertThrows(RuntimeException.class, () -> {
            tareaService.crear(1L, t);
        });
    }
}
