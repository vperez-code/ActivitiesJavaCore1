package tasks.task2;

public class Reverser {
    private String text;

    public Reverser(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public String firstWay(){
        String textToReverse = getText();
        int size = textToReverse.length();
        StringBuilder reverseText = new StringBuilder();
        for (int i = size-1 ; i >= 0 ; i--) {
            reverseText.append(textToReverse.charAt(i));
        }
        return reverseText.toString();
    }

    public String secondWay(){
        StringBuilder reversedText = new StringBuilder(getText());
        for (int i = 0; i < getText().length()/2; i++) {
            swaper(i,reversedText);

        }
        return reversedText.toString();
    }

    private void swaper(int index, StringBuilder st){
        char prov = st.charAt(index);
        st.setCharAt(index,st.charAt(getText().length()-index-1));
        st.setCharAt(getText().length()-index-1,prov);

    }
    public String thirdWay(){
        return new StringBuilder(getText()).reverse().toString();
    }
}
