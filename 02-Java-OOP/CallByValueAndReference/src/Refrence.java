public class Refrence {
    int x;

    public Refrence(int x) {
        this.x = x;
    }

    public Refrence() {
    }

    public void change(Refrence ob) {
        ob.x++;
    }

    // ob3=ob3.add(ob, ob2);
    public Refrence add(Refrence ob1, Refrence ob2) {
        Refrence ans = new Refrence();
        ans.x = ob1.x + ob2.x;
        return ans;
    }

    // ob4=ob3.add(ob2);
    public Refrence add(Refrence ob) {
        Refrence ans = new Refrence();
        ans.x = this.x + ob.x;
        return ans;
    }

    public boolean isEqual(Refrence ob) {
        return this.x == ob.x;
    }
}