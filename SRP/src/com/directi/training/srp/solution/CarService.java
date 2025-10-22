package com.directi.training.srp.exercise_refactored;

import java.util.List;

public class CarService
{
    private CarRepository repository;

    public CarService(CarRepository repository)
    {
        this.repository = repository;
    }

    public Car getBestCar()
    {
        List<Car> cars = repository.getAll();
        Car bestCar = null;
        for (Car car : cars) {
            if (bestCar == null || car.getModel().compareTo(bestCar.getModel()) > 0) {
                bestCar = car;
            }
        }
        return bestCar;
    }
}
