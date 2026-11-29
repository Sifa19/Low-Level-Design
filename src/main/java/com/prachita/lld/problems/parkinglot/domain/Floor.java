package com.prachita.lld.problems.parkinglot.domain;

import java.util.UUID;
import java.util.List;
import java.util.ArrayList;

public class Floor {
    private UUID id;
    private  int floorNumber;
    private List<ParkingSlot> slots;
}