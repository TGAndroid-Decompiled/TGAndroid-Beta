package defpackage;

import java.util.List;
public final class x53 implements ihb {
    public static final d61 c = new d61(new p41((byte) 3), vm7.b);
    public final kq5 a;
    public final long[] b;

    public x53(defpackage.bc9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x53.<init>(bc9):void");
    }

    @Override
    public final int b(long j) {
        int b = ifc.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override
    public final long i(int i) {
        boolean z;
        if (i < this.a.size()) {
            z = true;
        } else {
            z = false;
        }
        kze.f(z);
        return this.b[i];
    }

    @Override
    public final List m(long j) {
        int f = ifc.f(this.b, j, false);
        if (f == -1) {
            iq5 iq5Var = kq5.b;
            return bc9.e;
        }
        return (kq5) this.a.get(f);
    }

    @Override
    public final int q() {
        return this.a.size();
    }
}
