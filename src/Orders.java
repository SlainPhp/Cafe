import java.util.Random;

public enum Orders {
    BURGER, BORSCH, RABBIT, ROLLS, PIZZA, SOLYANKA, PASTA;


        private static final Random RANDOM = new Random();

        public static String getRandomState() {
            Orders[] values = Orders.values();
            Orders value = values[RANDOM.nextInt(values.length)];
            if (value == BURGER) {
                return "бургер";
            }
            if (value == BORSCH) {
                return "борщ";
            }
            if (value == RABBIT) {
                return "кролика";
            }
            if (value == ROLLS) {
                return "роллы";

            }
            if (value == PIZZA) {
                return "пиццу";

            }
            if (value == SOLYANKA) {
                return "солянку";
            }
            if (value == PASTA) {
                return "пасту";
            }
            return "Еды нет";
        }
    }
