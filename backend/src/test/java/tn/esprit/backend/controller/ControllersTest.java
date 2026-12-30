package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.*;
import tn.esprit.backend.service.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.*;

class ControllersTest {

    @Test
    void entreprise() {
        IEntrepriseService s = mock(IEntrepriseService.class);
        EntrepriseController c = new EntrepriseController(s);
        Entreprise e = mock(Entreprise.class);
        List<Entreprise> list = List.of(e);
        when(s.addEntreprise(e)).thenReturn(e);
        when(s.updateEntreprise(e)).thenReturn(e);
        when(s.getEntrepriseById(1L)).thenReturn(e);
        when(s.getAllEntreprises()).thenReturn(list);

        assertSame(e, c.addEntreprise(e));
        assertSame(e, c.updateEntreprise(e));
        assertSame(e, c.getEntrepriseById(1L));
        assertSame(list, c.getAllEntreprises());
        c.deleteEntreprise(1L);
        verify(s).deleteEntreprise(1L);
    }

    @Test
    void equipe() {
        IEquipeService s = mock(IEquipeService.class);
        EquipeController c = new EquipeController(s);
        Equipe e = mock(Equipe.class);
        List<Equipe> list = List.of(e);
        when(s.addEquipe(e)).thenReturn(e);
        when(s.updateEquipe(e)).thenReturn(e);
        when(s.getEquipeById(1L)).thenReturn(e);
        when(s.getAllEquipes()).thenReturn(list);
        when(s.getEquipesByEntreprise(2L)).thenReturn(list);
        when(s.assignEquipeToEntreprise(1L, 2L)).thenReturn(e);
        when(s.assignEquipeToProjet(1L, 3L)).thenReturn(e);

        assertSame(e, c.addEquipe(e));
        assertSame(e, c.updateEquipe(e));
        assertSame(e, c.getEquipeById(1L));
        assertSame(list, c.getAllEquipes());
        assertSame(list, c.getEquipesByEntreprise(2L));
        assertSame(e, c.assignEquipeToEntreprise(1L, 2L));
        assertSame(e, c.assignEquipeToProjet(1L, 3L));
        c.deleteEquipe(1L);
        verify(s).deleteEquipe(1L);
    }

    @Test
    void projet() {
        IProjetService s = mock(IProjetService.class);
        ProjetController c = new ProjetController(s);
        Projet p = mock(Projet.class);
        List<Projet> list = List.of(p);
        when(s.addProjet(p)).thenReturn(p);
        when(s.updateProjet(p)).thenReturn(p);
        when(s.getProjetById(1L)).thenReturn(p);
        when(s.getAllProjets()).thenReturn(list);

        assertSame(p, c.addProjet(p));
        assertSame(p, c.updateProjet(p));
        assertSame(p, c.getProjetById(1L));
        assertSame(list, c.getAllProjets());
        c.deleteProjet(1L);
        verify(s).deleteProjet(1L);
    }

    @Test
    void projetDetaille() {
        IProjetDetailleService s = mock(IProjetDetailleService.class);
        ProjetDetailleController c = new ProjetDetailleController(s);
        ProjetDetaille d = mock(ProjetDetaille.class);
        List<ProjetDetaille> list = List.of(d);
        when(s.addProjetDetaille(d)).thenReturn(d);
        when(s.updateProjetDetaille(d)).thenReturn(d);
        when(s.getProjetDetailleById(1L)).thenReturn(d);
        when(s.getAllProjetsDetailles()).thenReturn(list);
        when(s.getProjetDetaillesByProjet(2L)).thenReturn(list);
        when(s.assignProjetDetailleToProjet(1L, 2L)).thenReturn(d);

        assertSame(d, c.addProjetDetaille(d));
        assertSame(d, c.updateProjetDetaille(d));
        assertSame(d, c.getProjetDetailleById(1L));
        assertSame(list, c.getAllProjetsDetailles());
        assertSame(list, c.getProjetDetaillesByProjet(2L));
        assertSame(d, c.assignProjetDetailleToProjet(1L, 2L));
        c.deleteProjetDetaille(1L);
        verify(s).deleteProjetDetaille(1L);
    }
}
