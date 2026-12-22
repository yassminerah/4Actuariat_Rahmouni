
package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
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
        Entreprise entreprise = new Entreprise();
        when(entrepriseService.addEntreprise(entreprise)).thenReturn(entreprise);

        Entreprise result = entrepriseController.addEntreprise(entreprise);

        assertEquals(entreprise, result);
        verify(entrepriseService).addEntreprise(entreprise);
    }

    @Test
    void testUpdateEntreprise() {
        Entreprise entreprise = new Entreprise();
        when(entrepriseService.updateEntreprise(entreprise)).thenReturn(entreprise);

        Entreprise result = entrepriseController.updateEntreprise(entreprise);

        assertEquals(entreprise, result);
        verify(entrepriseService).updateEntreprise(entreprise);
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
