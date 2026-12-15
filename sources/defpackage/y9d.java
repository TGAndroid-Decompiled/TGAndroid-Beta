package defpackage;
public class y9d extends Exception {
    public final int a;

    public y9d(int i, String str) {
        super(str);
        this.a = i;
    }

    public y9d(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
