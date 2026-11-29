package defpackage;
public final class zoa extends ywb {
    public final short c;
    public final short d;

    public zoa(ywb ywbVar, int i, int i2) {
        super(ywbVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override
    public final void a(qk0 qk0Var, byte[] bArr) {
        qk0Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}
