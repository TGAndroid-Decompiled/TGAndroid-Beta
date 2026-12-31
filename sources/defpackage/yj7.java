package defpackage;
public final class yj7 extends Exception {
    public final byte a;

    public yj7(String str, Throwable th) {
        super(str, th);
        z6i.g(str, "Provided message must not be empty.");
        this.a = (byte) 13;
    }

    public yj7(String str, int i) {
        super(str);
        z6i.g(str, "Provided message must not be empty.");
        this.a = i;
    }
}
