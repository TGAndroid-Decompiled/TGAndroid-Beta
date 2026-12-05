package defpackage;
public class y6d extends Exception {
    public final int a;

    public y6d(int i, String str) {
        super(str);
        this.a = i;
    }

    public y6d(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
