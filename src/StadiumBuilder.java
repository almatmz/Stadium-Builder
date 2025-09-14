public class StadiumBuilder {
    private String name;
    private int capacity;
    private String location;
    private int sectors=4;
    private String roofType ;
    private String fieldType;

    public StadiumBuilder setName(String name) {
        this.name = name;
        return this;
    }

    public StadiumBuilder setCapacity(int capacity) {
        this.capacity = capacity;
        return this;
    }

    public StadiumBuilder setLocation(String location) {
        this.location = location;
        return this;
    }

    public StadiumBuilder setSectors(int sectors) {
        this.sectors = sectors;
        return this;
    }

    public StadiumBuilder setRoofType(String roofType) {
        this.roofType = roofType;
        return this;
    }

    public StadiumBuilder setFieldType(String fieldType) {
        this.fieldType = fieldType;
        return this;
    }

    public Stadium build() {
        if (name == null || capacity <= 0 || location == null) {
            throw new IllegalStateException("Name, capacity and location are required!");
        }
        return new Stadium(this);
    }

    public String getName() { return name; }
    public int getCapacity() { return capacity; }
    public String getLocation() { return location; }
    public int getSectors() { return sectors; }
    public String getRoofType() { return roofType; }
    public String getFieldType() { return fieldType; }
}
