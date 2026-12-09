package defpackage;

import java.util.List;
public final class z63 implements vmb {
    public static final m61 c = new m61(new y41((byte) 3), rq7.b);
    public final cu5 a;
    public final long[] b;

    public z63(defpackage.mh9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z63.<init>(mh9):void");
    }

    @Override
    public final int g(long j) {
        int b = wkc.b(this.b, j, false);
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
        p5f.f(z);
        return this.b[i];
    }

    @Override
    public final List m(long j) {
        int f = wkc.f(this.b, j, false);
        if (f == -1) {
            au5 au5Var = cu5.b;
            return mh9.e;
        }
        return (cu5) this.a.get(f);
    }

    @Override
    public final int q() {
        return this.a.size();
    }
}
