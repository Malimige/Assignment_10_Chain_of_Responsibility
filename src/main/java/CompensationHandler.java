public class CompensationHandler extends FeedbackHandler {

    @Override
    public void handleMessage(Message message) {

        if (message.getType() == MessageType.COMPENSATION_CLAIM) {

            System.out.println("Compensation claim received from: " + message.getSenderEmail());
            System.out.println("Claim review started: " + message.getContent());
            System.out.println("Decision: Compensation approved.\n");

        } else {
            super.handleMessage(message);
        }
    }
}