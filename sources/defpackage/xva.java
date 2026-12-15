package defpackage;
public final class xva extends h4c {
    public final short c;
    public final short d;

    public xva(h4c h4cVar, int i, int i2) {
        super(h4cVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override
    public final void a(al0 al0Var, byte[] bArr) {
        al0Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}
