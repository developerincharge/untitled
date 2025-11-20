package oops.anonymous;


public class LearnAnonymousClass {

//   class InnerClass extends OuterClass{
//   }

    // can make inner class without giving the name in outer class


  //  OuterClass obj = new OuterClass() {};  // object creation

    OuterClass obj = new OuterClass(){

       void run(){}
       public void outerMethod(){}
    };

    SuperInterface obj2 = new SuperInterface() {
        @Override
        public void interfaceMethod() {

        }
    };
    // () -> {}  Anonymous class (Lambda Function)
    SuperInterface obj3 = () ->  {
    };
}

class OuterClass{
    public void outerMethod(){
    }
}

@FunctionalInterface
interface SuperInterface{

    void interfaceMethod();


}