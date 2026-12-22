package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDetailleRequestDTO;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    private IProjetDetailleService projetDetailleService;

    @InjectMocks
    private ProjetDetailleController projetDetailleController;

    @Test
    void testAddProjetDetaille() {
        ProjetDetailleRequestDTO dto = new ProjetDetailleRequestDTO();
        dto.setDescription("Projet de test");
        dto.setTechnologie("Java");
        dto.setCoutProvisoire(1500.0);

        when(projetDetailleService.addProjetDetaille(any(ProjetDetaille.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ProjetDetaille result = projetDetailleController.addProjetDetaille(dto);

        assertEquals("Projet de test", result.getDescription());
        assertEquals("Java", result.getTechnologie());
        assertEquals(1500.0, result.getCoutProvisoire());
        verify(projetDetailleService).addProjetDetaille(any(ProjetDetaille.class));
    }

    @Test
    void testUpdateProjetDetaille() {
        ProjetDetailleRequestDTO dto = new ProjetDetailleRequestDTO();
        dto.setDescription("Projet modifié");
        dto.setTechnologie("Spring Boot");
        dto.setCoutProvisoire(2000.0);

        when(projetDetailleService.updateProjetDetaille(any(ProjetDetaille.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ProjetDetaille result = projetDetailleController.updateProjetDetaille(1L, dto);

        assertEquals(1L, result.getId());
        assertEquals("Projet modifié", result.getDescription());
        assertEquals("Spring Boot", result.getTechnologie());
        assertEquals(2000.0, result.getCoutProvisoire());
        verify(projetDetailleService).updateProjetDetaille(any(ProjetDetaille.class));
    }

    @Test
    void testDeleteProjetDetaille() {
        projetDetailleController.deleteProjetDetaille(1L);
        verify(projetDetailleService).deleteProjetDetaille(1L);
    }

    @Test
    void testGetProjetDetailleById() {
        ProjetDetaille projet = new ProjetDetaille();
        when(projetDetailleService.getProjetDetailleById(1L)).thenReturn(projet);

        ProjetDetaille result = projetDetailleController.getProjetDetailleById(1L);

        assertEquals(projet, result);
        verify(projetDetailleService).getProjetDetailleById(1L);
    }

    @Test
    void testGetAllProjetsDetailles() {
        List<ProjetDetaille> projets = List.of(
                new ProjetDetaille(), new ProjetDetaille()
        );
        when(projetDetailleService.getAllProjetsDetailles()).thenReturn(projets);

        List<ProjetDetaille> result = projetDetailleController.getAllProjetsDetailles();

        assertEquals(2, result.size());
        verify(projetDetailleService).getAllProjetsDetailles();
    }

    @Test
    void testGetProjetDetaillesByProjet() {
        List<ProjetDetaille> projets = List.of(
                new ProjetDetaille(), new ProjetDetaille()
        );
        when(projetDetailleService.getProjetDetaillesByProjet(1L)).thenReturn(projets);

        List<ProjetDetaille> result = projetDetailleController.getProjetDetaillesByProjet(1L);

        assertEquals(2, result.size());
        verify(projetDetailleService).getProjetDetaillesByProjet(1L);
    }

    @Test
    void testAssignProjetDetailleToProjet() {
        ProjetDetaille projet = new ProjetDetaille();
        when(projetDetailleService.assignProjetDetailleToProjet(1L, 2L)).thenReturn(projet);

        ProjetDetaille result = projetDetailleController.assignProjetDetailleToProjet(1L, 2L);

        assertEquals(projet, result);
        verify(projetDetailleService).assignProjetDetailleToProjet(1L, 2L);
    }
}
