package defpackage;

import java.util.List;
public final class w53 implements ljb {
    public static final p51 c = new p51(new b41((byte) 3), co7.b);
    public final or5 a;
    public final long[] b;

    public w53(defpackage.de9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w53.<init>(de9):void");
    }

    @Override
    public final int h(long j) {
        int b = mhc.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override
    public final long u(int i) {
        boolean z;
        if (i < this.a.size()) {
            z = true;
        } else {
            z = false;
        }
        y1f.f(z);
        return this.b[i];
    }

    @Override
    public final List w(long j) {
        int f = mhc.f(this.b, j, false);
        if (f == -1) {
            mr5 mr5Var = or5.b;
            return de9.e;
        }
        return (or5) this.a.get(f);
    }

    @Override
    public final int y() {
        return this.a.size();
    }
}
