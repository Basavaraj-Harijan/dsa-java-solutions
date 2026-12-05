public class MaxBalloons {

    public static int maxNumberOfBalloons(String text) {
        int[] count = new int[26];

        // 1. ಪ್ರತಿಯೊಂದು ಅಕ್ಷರ ಎಷ್ಟು ಬಾರಿ ಬಂದಿದೆ ಎಂದು ಎಣಿಸುವುದು
        for (int i = 0; i < text.length(); i++) {
            count[text.charAt(i) - 'a']++;
        }

        // 2. ಪ್ರತಿಯೊಂದು ಅಕ್ಷರದಿಂದ ಎಷ್ಟು "balloon" ಪದಗಳನ್ನು ಮಾಡಬಹುದು ಎಂದು ಲೆಕ್ಕ ಹಾಕುವುದು
        int b = count['b' - 'a'];
        int a = count['a' - 'a'];
        int l = count['l' - 'a'] / 2;
        int o = count['o' - 'a'] / 2;
        int n = count['n' - 'a'];

        // 3. ಎಲ್ಲಕ್ಕಿಂತ ಚಿಕ್ಕ ಸಂಖ್ಯೆಯನ್ನು ವಾಪಸ್ ಕೊಡುವುದು
        return Math.min(b, Math.min(a, Math.min(l, Math.min(o, n))));
    }

    public static void main(String[] args) {
        String text1 = "nlaebolko";
        String text2 = "loonbalxballpoon";
        String text3 = "leetcode";

        System.out.println("Output 1: " + maxNumberOfBalloons(text1)); // 1
        System.out.println("Output 2: " + maxNumberOfBalloons(text2)); // 2
        System.out.println("Output 3: " + maxNumberOfBalloons(text3)); // 0
    }
}