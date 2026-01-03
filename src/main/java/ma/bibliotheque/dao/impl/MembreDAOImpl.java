package ma.bibliotheque.dao.impl;

import ma.bibliotheque.dao.MembreDAO;
import ma.bibliotheque.model.Membre;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class MembreDAOImpl implements MembreDAO {

    private static final List<Membre> membres = new ArrayList<>();
    private static int idCounter = 1;

    public MembreDAOImpl() {
        if (membres.isEmpty()) {
            save(new Membre("Dupont", "Jean", "jean.dupont@email.com"));
            save(new Membre("Martin", "Sophie", "sophie.martin@email.com"));
            save(new Membre("Bernard", "Lucas", "lucas.bernard@email.com"));
        }
    }

    @Override
    public void save(Membre membre) {
        membre.setId(idCounter++);
        membres.add(membre);
    }

    @Override
    public Membre findById(int id) {
        return membres.stream()
                .filter(m -> m.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public Membre findByEmail(String email) {
        return membres.stream()
                .filter(m -> m.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Membre> findAll() {
        return new ArrayList<>(membres);
    }

    @Override
    public List<Membre> findActifs() {
        return membres.stream()
                .filter(Membre::isActif)
                .collect(Collectors.toList());
    }

    @Override
    public void update(Membre membre) {
        for (int i = 0; i < membres.size(); i++) {
            if (membres.get(i).getId() == membre.getId()) {
                membres.set(i, membre);
                return;
            }
        }
    }

    @Override
    public void delete(int id) {
        membres.removeIf(m -> m.getId() == id);
    }
}
