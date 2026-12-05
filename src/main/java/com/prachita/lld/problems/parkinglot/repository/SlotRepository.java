package com.prachita.lld.problems.parkinglot.repository;

import java.util.Optional;

import com.prachita.lld.problems.parkinglot.domain.ParkingSlot;
import com.prachita.lld.problems.parkinglot.enums.SlotType;

/**
 * SlotRepository
 */
public class SlotRepository {

    public Optional<ParkingSlot> allocateSlot(SlotType vehicleType){
        return  Optional.of(new ParkingSlot());

    }
}