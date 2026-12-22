package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetRequestDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    private IProjetService projetService;

    @InjectMocks
    private ProjetController projetController;

    @Test
    void testAddProjet() {
        ProjetRequestDTO dto = new ProjetRequestDTO();
        dto.setSujet("Projet Test");

        when(projetService.addProjet(any(Projet.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Projet result = projetController.addProjet(dto);

        assertEquals("Projet Test", result.getSujet());
        verify(projetService).addProjet(any(Projet.class));
    }

    @Test
    void testUpdateProjet() {
        ProjetRequestDTO dto = new ProjetRequestDTO();
        dto.setSujet("Projet Modifié");

        when(projetService.updateProjet(any(Projet.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Projet result = projetController.updateProjet(1L, dto);

        assertEquals(1L, result.getId());
        assertEquals("Projet Modifié", result.getSujet());
        verify(projetService).updateProjet(any(Projet.class));
    }

    @Test
    void testDeleteProjet() {
        projetController.deleteProjet(1L);
        verify(projetService).deleteProjet(1L);
    }

    @Test
    void testGetProjetById() {
        Projet projet = new Projet();
        when(projetService.getProjetById(1L)).thenReturn(projet);

        Projet result = projetController.getProjetById(1L);

        assertEquals(projet, result);
        verify(projetService).getProjetById(1L);
    }

    @Test
    void testGetAllProjets() {
        List<Projet> projets = List.of(new Projet(), new Projet());
        when(projetService.getAllProjets()).thenReturn(projets);

        List<Projet> result = projetController.getAllProjets();

        assertEquals(2, result.size());
        verify(projetService).getAllProjets();
    }
}
