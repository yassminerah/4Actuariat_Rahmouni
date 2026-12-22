
package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    private ProjetDetailleRepository projetDetailleRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetDetailleServiceImpl projetDetailleService;

    @Test
    void testAddProjetDetaille() {
        ProjetDetaille detail = ProjetDetaille.builder()
                .description("Description test")
                .technologie("Java")
                .coutProvisoire(1000.0)
                .dateDebut(LocalDate.of(2026, 1, 1))
                .build();

        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        ProjetDetaille result = projetDetailleService.addProjetDetaille(detail);

        assertNotNull(result);
        assertEquals(detail, result);
        verify(projetDetailleRepository).save(detail);
    }

    @Test
    void testUpdateProjetDetaille() {
        ProjetDetaille detail = ProjetDetaille.builder()
                .id(1L)
                .description("Description modifiee")
                .technologie("Spring Boot")
                .build();

        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        ProjetDetaille result = projetDetailleService.updateProjetDetaille(detail);

        assertEquals(detail, result);
        verify(projetDetailleRepository).save(detail);
    }

    @Test
    void testDeleteProjetDetaille() {
        Long id = 1L;

        projetDetailleService.deleteProjetDetaille(id);

        verify(projetDetailleRepository).deleteById(id);
    }

    @Test
    void testGetProjetDetailleByIdFound() {
        ProjetDetaille detail = new ProjetDetaille();
        detail.setId(1L);

        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(detail));

        ProjetDetaille result = projetDetailleService.getProjetDetailleById(1L);

        assertNotNull(result);
        assertEquals(detail, result);
    }

    @Test
    void testGetProjetDetailleByIdNotFound() {
        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.empty());

        ProjetDetaille result = projetDetailleService.getProjetDetailleById(1L);

        assertNull(result);
    }

    @Test
    void testGetAllProjetsDetailles() {
        List<ProjetDetaille> details = List.of(
                new ProjetDetaille(),
                new ProjetDetaille()
        );

        when(projetDetailleRepository.findAll()).thenReturn(details);

        List<ProjetDetaille> result = projetDetailleService.getAllProjetsDetailles();

        assertEquals(2, result.size());
        verify(projetDetailleRepository).findAll();
    }

    @Test
    void testGetProjetDetaillesByProjet() {
        Long projetId = 1L;
        List<ProjetDetaille> details = List.of(new ProjetDetaille());

        when(projetDetailleRepository.findByProjetId(projetId))
                .thenReturn(details);

        List<ProjetDetaille> result =
                projetDetailleService.getProjetDetaillesByProjet(projetId);

        assertEquals(1, result.size());
        verify(projetDetailleRepository).findByProjetId(projetId);
    }

    @Test
    void testAssignProjetDetailleToProjet() {
        ProjetDetaille detail = new ProjetDetaille();
        Projet projet = new Projet();

        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(detail));
        when(projetRepository.findById(2L))
                .thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        ProjetDetaille result =
                projetDetailleService.assignProjetDetailleToProjet(1L, 2L);

        assertNotNull(result);
        assertEquals(projet, result.getProjet());
        verify(projetDetailleRepository).save(detail);
    }
}
