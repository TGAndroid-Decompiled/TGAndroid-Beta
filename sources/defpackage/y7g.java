package defpackage;
public class y7g extends Exception {
    public final int a;

    public y7g(int i, String str) {
        super(str);
        this.a = i;
    }

    public y7g(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
