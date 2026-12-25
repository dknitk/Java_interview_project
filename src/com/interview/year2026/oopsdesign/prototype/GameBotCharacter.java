package com.interview.year2026.oopsdesign.prototype;

import java.util.ArrayList;
import java.util.List;

public class GameBotCharacter implements Clonable{

    private String name;
    private int health;
    private int attackPower;
    private List<String> weapons;

    public GameBotCharacter(String name, int health, int attackPower, List<String> weapons){
        // Expensive Operations
        System.out.println("Loading character animations from DB...");
        System.out.println("Loading sound effects from DB...");
        System.out.println("Preparing AI battle Settings File...");

        try{
            Thread.sleep(2000);
        }catch (InterruptedException e){
            System.out.println("Error in thread");
        }

        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
        this.weapons = weapons;
    }

    private GameBotCharacter(GameBotCharacter gbc){
        this.name = gbc.name;
        this.health = gbc.health;
        this.attackPower = gbc.attackPower;
        this.weapons = new ArrayList<>(gbc.weapons);
    }

    @Override
    public String toString() {
        return "GameBotCharacter{" +
                "name='" + name + '\'' +
                ", health=" + health +
                ", attackPower=" + attackPower +
                ", weapons=" + weapons +
                '}';
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setAttackPower(int attackPower) {
        this.attackPower = attackPower;
    }

    public void setWeapons(List<String> weapons) {
        this.weapons = weapons;
    }

    public List<String> getWeapons() {
        return weapons;
    }

    @Override
    public GameBotCharacter customizedClone() {
        return new GameBotCharacter(this);
    }
}
