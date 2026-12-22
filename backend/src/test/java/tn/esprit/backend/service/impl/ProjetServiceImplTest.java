
package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetServiceImpl projetService;

    @Test
    void testAddProjet() {
        Projet projet = new Projet();
        when(projetRepository.save(projet)).thenReturn(projet);

        Projet result = projetService.addProjet(projet);

        assertNotNull(result);
        assertEquals(projet, result);
        verify(projetRepository).save(projet);
    }

    @Test
    void testUpdateProjet() {
        Projet projet = new Projet();
        when(projetRepository.save(projet)).thenReturn(projet);

        Projet result = projetService.updateProjet(projet);

        assertEquals(projet, result);
        verify(projetRepository).save(projet);
    }

    @Test
    void testDeleteProjet() {
        Long id = 1L;

        projetService.deleteProjet(id);

        verify(projetRepository).deleteById(id);
    }

    @Test
    void testGetProjetByIdFound() {
        Projet projet = new Projet();
        when(projetRepository.findById(1L))
                .thenReturn(Optional.of(projet));

        Projet result = projetService.getProjetById(1L);

        assertNotNull(result);
        assertEquals(projet, result);
    }

    @Test
    void testGetProjetByIdNotFound() {
        when(projetRepository.findById(1L))
                .thenReturn(Optional.empty());

        Projet result = projetService.getProjetById(1L);

        assertNull(result);
    }

    @Test
    void testGetAllProjets() {
        List<Projet> projets = List.of(new Projet(), new Projet());
        when(projetRepository.findAll()).thenReturn(projets);

        List<Projet> result = projetService.getAllProjets();

        assertEquals(2, result.size());
        verify(projetRepository).findAll();
    }
}
