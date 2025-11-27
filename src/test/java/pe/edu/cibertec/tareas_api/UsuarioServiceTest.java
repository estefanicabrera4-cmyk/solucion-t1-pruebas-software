
package pe.edu.cibertec.tareas_api;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import pe.edu.cibertec.tareas_api.model.Usuario;
import pe.edu.cibertec.tareas_api.repository.UsuarioRepository;
import pe.edu.cibertec.tareas_api.service.UsuarioService;

public class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    public UsuarioServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void listarTodos() {
        Usuario u = new Usuario();
        u.setId(1L);
        u.setNombre("Juan Perez");
        when(usuarioRepository.findAll()).thenReturn(List.of(u));

        List<Usuario> res = usuarioService.listarTodos();

        assertNotNull(res);
        assertEquals(1, res.size());
        verify(usuarioRepository, times(1)).findAll();
    }

    @Test
    public void buscarPorId_Exitoso() {
        Usuario u = new Usuario();
        u.setId(1L);
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(u));

        Optional<Usuario> res = usuarioService.buscarPorId(1L);

        assertTrue(res.isPresent());
    }

    @Test
    public void crear_Exitoso() {
        Usuario u = new Usuario();
        u.setNombre("Nuevo");
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(u);

        Usuario res = usuarioService.crear(u);

        assertNotNull(res);
    }
}
