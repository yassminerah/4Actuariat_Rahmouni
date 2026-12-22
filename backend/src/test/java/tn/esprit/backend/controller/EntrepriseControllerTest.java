package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseRequestDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    private IEntrepriseService entrepriseService;

    @InjectMocks
    private EntrepriseController entrepriseController;

    @Test
    void testAddEntreprise() {
        EntrepriseRequestDTO dto = new EntrepriseRequestDTO();
        dto.setNom("Entreprise Test");
        dto.setAdresse("Tunis");

        when(entrepriseService.addEntreprise(any(Entreprise.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Entreprise result = entrepriseController.addEntreprise(dto);

        assertEquals("Entreprise Test", result.getNom());
        assertEquals("Tunis", result.getAdresse());
        verify(entrepriseService).addEntreprise(any(Entreprise.class));
    }

    @Test
    void testUpdateEntreprise() {
        EntrepriseRequestDTO dto = new EntrepriseRequestDTO();
        dto.setNom("Entreprise Modifiée");
        dto.setAdresse("Sousse");

        when(entrepriseService.updateEntreprise(any(Entreprise.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Entreprise result = entrepriseController.updateEntreprise(1L, dto);

        assertEquals(1L, result.getId());
        assertEquals("Entreprise Modifiée", result.getNom());
        assertEquals("Sousse", result.getAdresse());
        verify(entrepriseService).updateEntreprise(any(Entreprise.class));
    }

    @Test
    void testDeleteEntreprise() {
        entrepriseController.deleteEntreprise(1L);
        verify(entrepriseService).deleteEntreprise(1L);
    }

    @Test
    void testGetEntrepriseById() {
        Entreprise entreprise = new Entreprise();
        when(entrepriseService.getEntrepriseById(1L)).thenReturn(entreprise);

        Entreprise result = entrepriseController.getEntrepriseById(1L);

        assertEquals(entreprise, result);
        verify(entrepriseService).getEntrepriseById(1L);
    }

    @Test
    void testGetAllEntreprises() {
        List<Entreprise> entreprises = List.of(
                new Entreprise(), new Entreprise()
        );
        when(entrepriseService.getAllEntreprises()).thenReturn(entreprises);

        List<Entreprise> result = entrepriseController.getAllEntreprises();

        assertEquals(2, result.size());
        verify(entrepriseService).getAllEntreprises();
    }
}
