package oops.interfaces;

public class InterviewQuestionProcessor {
      public static void process(InterviewQuestion question){
          // this a s typical implementation of the loosely coupled system
          // this class  knows nothing about the questions implementation
          // THIS IS PURE ABSTRACTION
          // Single responsibility: Process any interview questions
          question.execute();
    }
}
