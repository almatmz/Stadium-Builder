public class Stadium {
    private final String name;
    private final int capacity;
    private final String location;
    private final int sectors;
    private final String roofType;
    private final String fieldType;

    public Stadium(StadiumBuilder builder) {
        this.name = builder.getName();
        this.capacity = builder.getCapacity();
        this.location = builder.getLocation();
        this.sectors = builder.getSectors();
        this.roofType = builder.getRoofType();
        this.fieldType = builder.getFieldType();
    }


    public String getName() { return name; }
    public int getCapacity() { return capacity; }
    public String getLocation() { return location; }
    public int getSectors() { return sectors; }
    public String getRoofType() { return roofType; }
    public String getFieldType() { return fieldType; }

    @Override
    public String toString() {
        return "Stadium{" +
                "name='" + name + '\'' +
                ", capacity=" + capacity +
                ", location='" + location + '\'' +
                ", sectors=" + sectors +
                ", roofType='" + roofType + '\'' +
                ", fieldType='" + fieldType + '\'' +
                '}';
    }
}

