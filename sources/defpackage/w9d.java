package defpackage;
public class w9d extends Exception {
    public final int a;

    public w9d(int i, String str) {
        super(str);
        this.a = i;
    }

    public w9d(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
