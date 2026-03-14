public class GeneralFeedbackHandler extends FeedbackHandler {

    @Override
    public void handleMessage(Message message) {

        if (message.getType() == MessageType.GENERAL_FEEDBACK) {

            System.out.println("General feedback received.");
            System.out.println("Sender: " + message.getSenderEmail());
            System.out.println("Feedback: " + message.getContent());
            System.out.println("Thank you for your feedback!\n");

        } else {
            super.handleMessage(message);
        }
    }
}