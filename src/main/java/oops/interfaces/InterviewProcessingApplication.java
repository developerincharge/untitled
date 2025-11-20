package oops.interfaces;

public class InterviewProcessingApplication {
    public static void main(String[] args) {
        // Process different types of interviews
        InterviewQuestionProcessor.process(new FinanceInterviewQuestions());
        InterviewQuestionProcessor.process(new ComputerScienceQuestions());
        InterviewQuestionProcessor.process(new ArtificialIntelligenceQuestions());
        InterviewQuestionProcessor.process(new AlgorithmsInterviewQuestion());
        // Adding new type is easy - OCP in action!
        InterviewQuestionProcessor.process(new DevOpsInterviewQuestion());
    }
}