package defpackage;
public final class yxa extends z6c {
    public final short c;
    public final short d;

    public yxa(z6c z6cVar, int i, int i2) {
        super(z6cVar);
        this.c = (short) i;
        this.d = (short) i2;
    }

    @Override
    public final void a(zk0 zk0Var, byte[] bArr) {
        zk0Var.b(this.c, this.d);
    }

    public final String toString() {
        short s = this.d;
        return "<" + Integer.toBinaryString((this.c & ((1 << s) - 1)) | (1 << s) | (1 << s)).substring(1) + '>';
    }
}
