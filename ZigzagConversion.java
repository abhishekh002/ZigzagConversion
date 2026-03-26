public class ZigzagConversion {

    public String convert(String s, int numRows) {
        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }

        StringBuilder[] rows = new StringBuilder[numRows];
        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }

        int r = 0;
        int dir = -1;

        for (char ch : s.toCharArray()) {
            if (r == 0 || r == numRows - 1) {
                dir = -dir;
            }
            rows[r].append(ch);
            r += dir;
        }

        StringBuilder result = new StringBuilder();
        for (StringBuilder row : rows) {
            result.append(row);
        }

        return result.toString();
    }
}