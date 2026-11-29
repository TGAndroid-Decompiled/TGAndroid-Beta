package defpackage;
public final class ygc {
    public final byte a;
    public final byte b;

    public ygc(int i) {
        this.a = (byte) (i & 224);
        this.b = (byte) (i & 31);
    }

    public ygc(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
