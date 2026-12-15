package defpackage;
public final class xnc {
    public final byte a;
    public final byte b;

    public xnc(int i) {
        this.a = (byte) (i & 224);
        this.b = (byte) (i & 31);
    }

    public xnc(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
