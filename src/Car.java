public class Car implements Comparable<Car> {
    String makeModel;
    double engineSizeL;
    int prodYear;

    public Car(String makeModel, double engineSizeL, int prodYear) {
        this.makeModel = makeModel;
        this.engineSizeL = engineSizeL;
        this.prodYear = prodYear;
    }

    @Override
    public String toString() {
        return makeModel + " | " + engineSizeL + "L | " + prodYear;
    }

    @Override
    public int compareTo(Car other) {
        return this.makeModel.compareToIgnoreCase(other.makeModel);
    }
}

