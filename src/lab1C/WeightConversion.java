package lab1C;

public class WeightConversion {

    public static void main(String[] args) {

        Utils utils = new Utils();

        int pounds = utils.getInt("Enter a weight in pounds: ");
        convertInputToStonesPounds(pounds);

        int kg = utils.getInt("Enter a weight in kilograms: ");
        convertKgsToStonesPounds(kg);
    }

    public static void convertInputToStonesPounds(int pounds) {

        int stones = pounds / 14;
        int remainingPounds = pounds % 14;

        System.out.println(
                pounds + " pounds is "
                + stones + " stone and "
                + remainingPounds + " pounds."
        );
    }

    public static void convertKgsToStonesPounds(int kg) {

        double pounds = kg * 2.20462;

        int wholePounds = (int) pounds;

        convertInputToStonesPounds(wholePounds);
    }
}