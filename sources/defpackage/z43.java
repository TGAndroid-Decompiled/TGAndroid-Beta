package defpackage;

import java.util.List;
public final class z43 implements khb {
    public static final l61 c = new l61(new v41((byte) 3), ko7.b);
    public final vr5 a;
    public final long[] b;

    public z43(defpackage.wd9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z43.<init>(wd9):void");
    }

    @Override
    public final long F(int i) {
        boolean z;
        if (i < this.a.size()) {
            z = true;
        } else {
            z = false;
        }
        a7i.f(z);
        return this.b[i];
    }

    @Override
    public final List Z(long j) {
        int f = pjf.f(this.b, j, false);
        if (f == -1) {
            mp4 mp4Var = vr5.b;
            return wd9.e;
        }
        return (vr5) this.a.get(f);
    }

    @Override
    public final int e(long j) {
        int b = pjf.b(this.b, j, false);
        if (b < this.a.size()) {
            return b;
        }
        return -1;
    }

    @Override
    public final int y0() {
        return this.a.size();
    }
}
