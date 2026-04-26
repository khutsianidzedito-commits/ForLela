package org.example;

public class Main {
    public static void main(String[] args) {

        //პირველი დავალება//
        int i = 1;
        while (i <= 10) {
            System.out.println("3*" + i + "=" + (3 * i));
            i++;
        }

        //მეორე დავალება//
        String text = "იური და ჟიური";
        int sigrdze = text.length();
        if (sigrdze % 2 == 0) {
            System.out.println("ლუწი");
        } else {
            System.out.println("კენტი");
        }

        //მესამე დავალება//
        int zita[] = {1, 2, 3, 4, 5};
        for (int i2 = 0; i2 < zita.length; i2++) {
            if (i2 == 4) {
                continue;
            }
            System.out.println(zita[i2]);
        }

        //მეოთხე დავალება//
        String text2 = "გამარჯობა";
        int gita = 0;
        for (int i3 = 0; i3 < text2.length(); i3++) {
            if (text2.charAt(i3) == 'ა' || text2.charAt(i3) == 'ე' ||
                    text2.charAt(i3) == 'ი' || text2.charAt(i3) == 'ო' ||
                    text2.charAt(i3) == 'უ') {
                gita++;
            }
        }
        System.out.println(gita);

        //მეხუთე დავალება//
        String text3 = "ჰაი";
        int tanxmovani = 0;
        int i4 = 0;
        while (i4 < text3.length()) {
            char c = text3.charAt(i4);
            if (c != 'ა' && c != 'ე' && c != 'ი' && c != 'ო' && c != 'უ' && c != ' ') {
                tanxmovani++;
            }
            i4++;
        }
        System.out.println(tanxmovani);

    }
}