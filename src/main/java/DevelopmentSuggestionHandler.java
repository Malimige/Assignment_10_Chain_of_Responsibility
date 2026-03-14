public class DevelopmentSuggestionHandler extends FeedbackHandler {

    @Override
    public void handleMessage(Message message) {

        if (message.getType() == MessageType.DEVELOPMENT_SUGGESTION) {

            System.out.println("Development suggestion received.");
            System.out.println("Sender: " + message.getSenderEmail());
            System.out.println("Suggestion logged for review: " + message.getContent() + "\n");

        } else {
            super.handleMessage(message);
        }
    }
}