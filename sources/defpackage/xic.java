package defpackage;
public final class xic {
    public final byte a;
    public final byte b;

    public xic(int i) {
        this.a = (byte) (i & 224);
        this.b = (byte) (i & 31);
    }

    public xic(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
