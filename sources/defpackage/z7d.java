package defpackage;
public class z7d extends Exception {
    public final int a;

    public z7d(int i, String str) {
        super(str);
        this.a = i;
    }

    public z7d(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
