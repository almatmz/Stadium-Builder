public class Main {
    public static void main(String[] args) {
        Stadium bernabeu = new StadiumBuilder()
                .setName("Santiago Bernabeu")
                .setCapacity(75000)
                .setLocation("Madrid, Spain")
                .setSectors(4)
                .setRoofType("CloseD Roof")
                .setFieldType("Natural Grass")
                .build();

        Stadium trafford = new StadiumBuilder()
                .setName("Old TrafforD")
                .setCapacity(80000)
                .setLocation("ManChester, UK")
                .setRoofType("Open Roof")
                .build();

        System.out.println(bernabeu);
        System.out.println(trafford);
    }
}
