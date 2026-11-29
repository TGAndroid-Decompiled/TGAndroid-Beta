package defpackage;

import java.nio.ByteBuffer;
public abstract class zkb {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;

    public zkb() {
        if (odf.F == null) {
            odf.F = new odf((byte) 28);
        }
    }

    public final int a(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }
}
