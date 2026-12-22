package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EquipeRequestDTO;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    private IEquipeService equipeService;

    @InjectMocks
    private EquipeController equipeController;

    @Test
    void testAddEquipe() {
        EquipeRequestDTO dto = new EquipeRequestDTO();
        dto.setNom("Equipe Test");
        dto.setSpecialite("Informatique");

        when(equipeService.addEquipe(any(Equipe.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Equipe result = equipeController.addEquipe(dto);

        assertEquals("Equipe Test", result.getNom());
        assertEquals("Informatique", result.getSpecialite());
        verify(equipeService).addEquipe(any(Equipe.class));
    }

    @Test
    void testUpdateEquipe() {
        EquipeRequestDTO dto = new EquipeRequestDTO();
        dto.setNom("Equipe Modifiée");
        dto.setSpecialite("Finance");

        when(equipeService.updateEquipe(any(Equipe.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Equipe result = equipeController.updateEquipe(1L, dto);

        assertEquals(1L, result.getId());
        assertEquals("Equipe Modifiée", result.getNom());
        assertEquals("Finance", result.getSpecialite());
        verify(equipeService).updateEquipe(any(Equipe.class));
    }

    @Test
    void testDeleteEquipe() {
        equipeController.deleteEquipe(1L);
        verify(equipeService).deleteEquipe(1L);
    }

    @Test
    void testGetEquipeById() {
        Equipe equipe = new Equipe();
        when(equipeService.getEquipeById(1L)).thenReturn(equipe);

        Equipe result = equipeController.getEquipeById(1L);

        assertEquals(equipe, result);
        verify(equipeService).getEquipeById(1L);
    }

    @Test
    void testGetAllEquipes() {
        List<Equipe> equipes = List.of(new Equipe(), new Equipe());
        when(equipeService.getAllEquipes()).thenReturn(equipes);

        List<Equipe> result = equipeController.getAllEquipes();

        assertEquals(2, result.size());
        verify(equipeService).getAllEquipes();
    }

    @Test
    void testGetEquipesByEntreprise() {
        List<Equipe> equipes = List.of(new Equipe(), new Equipe());
        when(equipeService.getEquipesByEntreprise(1L)).thenReturn(equipes);

        List<Equipe> result = equipeController.getEquipesByEntreprise(1L);

        assertEquals(2, result.size());
        verify(equipeService).getEquipesByEntreprise(1L);
    }

    @Test
    void testAssignEquipeToEntreprise() {
        Equipe equipe = new Equipe();
        when(equipeService.assignEquipeToEntreprise(1L, 2L)).thenReturn(equipe);

        Equipe result = equipeController.assignEquipeToEntreprise(1L, 2L);

        assertEquals(equipe, result);
        verify(equipeService).assignEquipeToEntreprise(1L, 2L);
    }

    @Test
    void testAssignEquipeToProjet() {
        Equipe equipe = new Equipe();
        when(equipeService.assignEquipeToProjet(1L, 2L)).thenReturn(equipe);

        Equipe result = equipeController.assignEquipeToProjet(1L, 2L);

        assertEquals(equipe, result);
        verify(equipeService).assignEquipeToProjet(1L, 2L);
    }
}
