package defpackage;

import java.util.List;
public final class x63 implements rmb {
    public static final m61 c = new m61(new y41((byte) 3), eq7.b);
    public final bu5 a;
    public final long[] b;

    public x63(defpackage.dh9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x63.<init>(dh9):void");
    }

    @Override
    public final int g(long j) {
        int b = nkc.b(this.b, j, false);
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
        g5f.f(z);
        return this.b[i];
    }

    @Override
    public final List n(long j) {
        int f = nkc.f(this.b, j, false);
        if (f == -1) {
            zt5 zt5Var = bu5.b;
            return dh9.e;
        }
        return (bu5) this.a.get(f);
    }

    @Override
    public final int s() {
        return this.a.size();
    }
}
