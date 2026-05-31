public class DigitSum {
        public String digitSum(String s, int k) {
            while (s.length() > k) {
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < s.length(); i += k) {
                    String part = s.substring(i, Math.min(i + k, s.length()));
                    int sum = 0;

                    for (char c : part.toCharArray()) {
                        sum += c - '0';
                    }
                    sb.append(sum);
                }
                s = sb.toString();
            }
            return s;
        }


        public static void main(String[] args) {
            DigitSum ds=new DigitSum();
            String s = "2243";
            int k = 2;
            System.out.println(ds.digitSum(s, k));
        }
    }


