package com.distribution.models;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AllocationModel {
    Integer roBuget;
    Integer roTaxa;
    Integer enBuget;
    Integer enTaxa;
    Integer mdRoBuget;
    Integer mdEnBuget;

    public void decrementRoBuget() {
        this.roBuget = this.roBuget - 1;
    }

    public void decrementRoTaxa() {
        this.roTaxa = this.roTaxa - 1;
    }

    public void decrementEnBuget() {
        this.enBuget = this.enBuget - 1;
    }

    public void decrementEnTaxa() {
        this.enTaxa = this.enTaxa - 1;
    }

    public void decrementMdRoBuget() {
        this.mdRoBuget = this.mdRoBuget - 1;
    }

    public void decrementMdEnBuget() {
        this.mdEnBuget = this.mdEnBuget - 1;
    }
}
