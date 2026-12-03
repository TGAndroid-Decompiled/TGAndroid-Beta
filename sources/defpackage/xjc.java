package defpackage;
public final class xjc {
    public final byte a;
    public final byte b;

    public xjc(int i) {
        this.a = (byte) (i & 224);
        this.b = (byte) (i & 31);
    }

    public xjc(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
