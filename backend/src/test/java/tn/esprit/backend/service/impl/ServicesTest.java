package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.*;
import tn.esprit.backend.repository.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ServicesTest {

    @Test
    void entreprise() {
        EntrepriseRepository r = mock(EntrepriseRepository.class);
        EntrepriseServiceImpl s = new EntrepriseServiceImpl(r);
        Entreprise e = mock(Entreprise.class);
        List<Entreprise> list = List.of(e);
        when(r.save(e)).thenReturn(e);
        when(r.findById(1L)).thenReturn(Optional.of(e));
        when(r.findAll()).thenReturn(list);

        assertSame(e, s.addEntreprise(e));
        assertSame(e, s.updateEntreprise(e));
        assertSame(e, s.getEntrepriseById(1L));
        assertNull(s.getEntrepriseById(99L));
        assertSame(list, s.getAllEntreprises());
        s.deleteEntreprise(1L);
        verify(r).deleteById(1L);
    }

    @Test
    void equipe() {
        EquipeRepository r = mock(EquipeRepository.class);
        EntrepriseRepository entreprises = mock(EntrepriseRepository.class);
        ProjetRepository projets = mock(ProjetRepository.class);
        EquipeServiceImpl s = new EquipeServiceImpl(r, entreprises, projets);
        Equipe e = mock(Equipe.class);
        Entreprise entreprise = mock(Entreprise.class);
        List<Equipe> list = List.of(e);
        when(r.save(e)).thenReturn(e);
        when(r.findById(1L)).thenReturn(Optional.of(e));
        when(r.findAll()).thenReturn(list);
        when(r.findByEntrepriseId(2L)).thenReturn(list);
        when(entreprises.findById(2L)).thenReturn(Optional.of(entreprise));
        when(projets.findById(3L)).thenReturn(Optional.of(mock(Projet.class)));

        assertSame(e, s.addEquipe(e));
        assertSame(e, s.updateEquipe(e));
        assertSame(e, s.getEquipeById(1L));
        assertSame(list, s.getAllEquipes());
        assertSame(list, s.getEquipesByEntreprise(2L));
        assertSame(e, s.assignEquipeToEntreprise(1L, 2L));
        verify(e).setEntreprise(entreprise);
        assertSame(e, s.assignEquipeToProjet(1L, 3L));
        verify(e).getProjets();
        s.deleteEquipe(1L);
        verify(r).deleteById(1L);
    }

    @Test
    void projet() {
        ProjetRepository r = mock(ProjetRepository.class);
        ProjetServiceImpl s = new ProjetServiceImpl(r);
        Projet p = mock(Projet.class);
        List<Projet> list = List.of(p);
        when(r.save(p)).thenReturn(p);
        when(r.findById(1L)).thenReturn(Optional.of(p));
        when(r.findAll()).thenReturn(list);

        assertSame(p, s.addProjet(p));
        assertSame(p, s.updateProjet(p));
        assertSame(p, s.getProjetById(1L));
        assertSame(list, s.getAllProjets());
        s.deleteProjet(1L);
        verify(r).deleteById(1L);
    }

    @Test
    void projetDetaille() {
        ProjetDetailleRepository r = mock(ProjetDetailleRepository.class);
        ProjetRepository projets = mock(ProjetRepository.class);
        ProjetDetailleServiceImpl s = new ProjetDetailleServiceImpl(r, projets);
        ProjetDetaille d = mock(ProjetDetaille.class);
        Projet p = mock(Projet.class);
        List<ProjetDetaille> list = List.of(d);
        when(r.save(d)).thenReturn(d);
        when(r.findById(1L)).thenReturn(Optional.of(d));
        when(r.findAll()).thenReturn(list);
        when(r.findByProjetId(2L)).thenReturn(list);
        when(projets.findById(2L)).thenReturn(Optional.of(p));

        assertSame(d, s.addProjetDetaille(d));
        assertSame(d, s.updateProjetDetaille(d));
        assertSame(d, s.getProjetDetailleById(1L));
        assertSame(list, s.getAllProjetsDetailles());
        assertSame(list, s.getProjetDetaillesByProjet(2L));
        assertSame(d, s.assignProjetDetailleToProjet(1L, 2L));
        verify(d).setProjet(p);
        s.deleteProjetDetaille(1L);
        verify(r).deleteById(1L);
    }
}
