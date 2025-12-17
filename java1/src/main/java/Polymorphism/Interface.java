package Polymorphism;

interface Interface {
    void m1();
    void m2();
}
abstract class Child3 implements Interface{

  public void m1(){

    }

}
class Child4  extends Child3 implements Interface {

    public void m2(){

    }
}