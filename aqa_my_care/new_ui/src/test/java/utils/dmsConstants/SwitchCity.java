package utils.dmsConstants;
public class SwitchCity {

        static double amount;

        public static double getCityTariff(CityTarifName cityTarifName) {
            switch (cityTarifName) {
                case Moscow:
                    amount = 2.5;
                    break;
                case SaintPetersburg:
                    amount = 2.4;
                    break;
                case NizhniyNovgorod, Ekaterinburg, Novosibirsk, RostovOnDon, Kazan, Saratov, Samara, Chelyabinsk:
                    amount = 2.2;
                    break;
                case Khabarovsk, Krasnoyarsk, Vladivostok:
                    amount = 2.6;
                    break;
                default:
                    System.out.println("default");
            }
            return  amount;}

    }

