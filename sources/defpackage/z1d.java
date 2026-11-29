package defpackage;
public class z1d extends Exception {
    public final int a;

    public z1d(int i, String str) {
        super(str);
        this.a = i;
    }

    public z1d(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
