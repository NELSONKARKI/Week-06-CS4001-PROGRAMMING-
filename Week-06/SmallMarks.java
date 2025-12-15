class SmallMarks {
    public static void main(String[] args) {

        int[][] marks = {
            {80, 75},
            {90, 85}
        };

        // print marks
        for (int i = 0; i < marks.length; i++) {
            for (int j = 0; j < marks[i].length; j++) {
                System.out.println(marks[i][j]);
            }
        }

        // total for each student
        for (int i = 0; i < marks.length; i++) {
            int sum = 0;
            for (int j = 0; j < marks[i].length; j++) {
                sum = sum + marks[i][j];
            }
            System.out.println("Total = " + sum);
        }
    }
}
