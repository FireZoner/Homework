/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.yaml.homework.main;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author zubbo
 */
public class Carnaval {
    
    private final List<Participant> participants;

    public Carnaval() {
        participants = new ArrayList<>();
    }

    public void dance(){
        System.out.println("Танцуют Все!");
        System.out.println("=================");
        
        participants.forEach(Participant::dance);
        
        System.out.println("=================");
        System.out.println("Всего танцоров: " + participants.size());
    }
    
    public void addParticipant(Participant p){
        participants.add(p);
    }
    
    public void addAllParticipants(List<Participant> newParticipants) {
        participants.addAll(newParticipants);
    }
}