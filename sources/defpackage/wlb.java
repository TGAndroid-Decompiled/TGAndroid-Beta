package defpackage;

import java.nio.ByteBuffer;
public abstract class wlb {
    public int a;
    public ByteBuffer b;
    public int c;
    public int d;

    public wlb() {
        if (uef.F == null) {
            uef.F = new uef((byte) 28);
        }
    }

    public final int a(int i) {
        if (i < this.d) {
            return this.b.getShort(this.c + i);
        }
        return 0;
    }
}
