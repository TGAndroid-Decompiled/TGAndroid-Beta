package defpackage;

import java.nio.ByteBuffer;
public final class xa3 {
    public long a;
    public final h40 b;
    public final lj1 c;
    public final ya3 d;

    public xa3(ya3 ya3Var, h40 h40Var, lj1 lj1Var, long j) {
        this.d = ya3Var;
        this.b = h40Var;
        this.a = j;
        this.c = lj1Var;
    }

    public final void a(long j, ByteBuffer byteBuffer) {
        boolean z;
        if (j >= this.a) {
            z = true;
        } else {
            z = false;
        }
        a7i.f(z);
        byteBuffer.position((((int) (j - this.a)) * this.b.d) + byteBuffer.position());
        this.a = j;
    }
}
