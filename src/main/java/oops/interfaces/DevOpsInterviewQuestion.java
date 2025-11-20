package oops.interfaces;

// We can easily add new question types without changing existing code
public class DevOpsInterviewQuestion implements InterviewQuestion {
    @Override
    public void execute() {
        System.out.println("DevOps and Cloud Questions");
    }
}

// No changes needed to InterviewQuestionProcessor or other existing classes!