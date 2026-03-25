package com.codurance.lsp;

public class FillingStation {

    public void refuel(Refuelable vehicle) {
        vehicle.fillUpWithFuel();
    }

    public void charge(Chargeable vehicle) {
        vehicle.chargeBattery();
    }
}