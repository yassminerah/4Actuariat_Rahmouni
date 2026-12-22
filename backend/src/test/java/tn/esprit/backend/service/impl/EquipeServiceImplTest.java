
package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    private EquipeRepository equipeRepository;

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private EquipeServiceImpl equipeService;

    @Test
    void testAddEquipe() {
        Equipe equipe = new Equipe();
        equipe.setNom("Equipe Test");

        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.addEquipe(equipe);

        assertNotNull(result);
        assertEquals(equipe, result);
        verify(equipeRepository).save(equipe);
    }

    @Test
    void testUpdateEquipe() {
        Equipe equipe = new Equipe();
        equipe.setId(1L);
        equipe.setNom("Equipe Modifiee");

        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.updateEquipe(equipe);

        assertEquals(equipe, result);
        verify(equipeRepository).save(equipe);
    }

    @Test
    void testDeleteEquipe() {
        Long id = 1L;

        equipeService.deleteEquipe(id);

        verify(equipeRepository).deleteById(id);
    }

    @Test
    void testGetEquipeByIdFound() {
        Equipe equipe = new Equipe();
        equipe.setId(1L);

        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));

        Equipe result = equipeService.getEquipeById(1L);

        assertNotNull(result);
        assertEquals(equipe, result);
    }

    @Test
    void testGetEquipeByIdNotFound() {
        when(equipeRepository.findById(1L))
                .thenReturn(Optional.empty());

        Equipe result = equipeService.getEquipeById(1L);

        assertNull(result);
    }

    @Test
    void testGetAllEquipes() {
        List<Equipe> equipes = List.of(new Equipe(), new Equipe());

        when(equipeRepository.findAll()).thenReturn(equipes);

        List<Equipe> result = equipeService.getAllEquipes();

        assertEquals(2, result.size());
        verify(equipeRepository).findAll();
    }

    @Test
    void testGetEquipesByEntreprise() {
        Long entrepriseId = 1L;
        List<Equipe> equipes = List.of(new Equipe(), new Equipe());

        when(equipeRepository.findByEntrepriseId(entrepriseId))
                .thenReturn(equipes);

        List<Equipe> result =
                equipeService.getEquipesByEntreprise(entrepriseId);

        assertEquals(2, result.size());
        verify(equipeRepository).findByEntrepriseId(entrepriseId);
    }

    @Test
    void testAssignEquipeToEntreprise() {
        Equipe equipe = new Equipe();
        Entreprise entreprise = new Entreprise();

        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(2L))
                .thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToEntreprise(1L, 2L);

        assertNotNull(result);
        assertEquals(entreprise, result.getEntreprise());
        verify(equipeRepository).save(equipe);
    }

    @Test
    void testAssignEquipeToProjet() {
        Equipe equipe = new Equipe();
        Projet projet = new Projet();

        when(equipeRepository.findById(1L))
                .thenReturn(Optional.of(equipe));
        when(projetRepository.findById(2L))
                .thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToProjet(1L, 2L);

        assertNotNull(result);
        assertTrue(result.getProjets().contains(projet));
        verify(equipeRepository).save(equipe);
    }
}
