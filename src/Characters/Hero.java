package adventure.Characters;

import adventure.item.Backpack;
import adventure.spell.Spell;
import adventure.world.Location;

import java.util.ArrayList;
import java.util.List;

public class Hero extends GameCharacter {

    // Attributs spécifiques au héros
    private int mana;
    private Backpack backpack;
    private List<Spell> learnedSpells;
    private Location currentLocation;

    // Nombre maximum d'objets dans le sac
    private static final int MAX_ITEMS = 5;

    // Constructeur du héros
    public Hero(String name, Location startingLocation) {
        super(name, 100);

        this.mana = 50;
        this.backpack = new Backpack(MAX_ITEMS);
        this.learnedSpells = new ArrayList<>();
        this.currentLocation = startingLocation;
    }

    // Retourne les points de mana actuels
    public int getMana() {
        return mana;
    }

    // Retourne le sac à dos du héros
    public Backpack getBackpack() {
        return backpack;
    }

    // Retourne la position actuelle du héros
    public Location getCurrentLocation() {
        return currentLocation;
    }

    // Déplace le héros vers une nouvelle position
    public void setCurrentLocation(Location location) {
        if (location != null) {
            this.currentLocation = location;
        }
    }

    // Vérifie et consomme les points de mana
    public boolean useMana(int amount) {
        if (amount < 0 || mana < amount) {
            return false;
        }

        mana -= amount;
        return true;
    }

    // Restaure les points de mana sans dépasser 50
    public void restoreMana(int amount) {
        if (amount > 0) {
            mana = Math.min(50, mana + amount);
        }
    }

    // Permet au héros d'apprendre un nouveau sort
    public void learnSpell(Spell spell) {
        if (spell != null && !learnedSpells.contains(spell)) {
            learnedSpells.add(spell);
        }
    }

    // Retourne la liste des sorts appris
    public List<Spell> getLearnedSpells() {
        return List.copyOf(learnedSpells);
    }

    // Interaction spécifique au héros
    @Override
    public String interact() {
        return "The hero is ready to continue the mission.";
    }