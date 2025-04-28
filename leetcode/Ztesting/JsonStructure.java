package Ztesting;

public class JsonStructure {
    public static class LeetcodeEntry {
        private String question;
        private String leetcodeLink;
        private String code;

        // Getters and Setters
        public String getQuestion() {
            return question;
        }

        public void setQuestion(String question) {
            this.question = question;
        }

        public String getLeetcodeLink() {
            return leetcodeLink;
        }

        public void setLeetcodeLink(String link) {
            this.leetcodeLink = link;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        @Override
        public String toString() {
            return "Question{" +
                    "question='" + question + '\'' +
                    ", link='" + leetcodeLink + '\'' +
                    ", code='" + code + '\'' +
                    '}';
        }
    }

}
