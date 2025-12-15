class MiniSeating {
    public static void main(String[] args) {

        String[][] seats = new String[2][3];

        seats[0][0] = "Ram";
        seats[0][1] = "Sita";
        seats[0][2] = "Hari";

        // print seating
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j] == null) {
                    System.out.println("empty");
                } else {
                    System.out.println(seats[i][j]);
                }
            }
        }
    }
}
