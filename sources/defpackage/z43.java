package defpackage;

import java.util.List;
public final class z43 implements ygb {
    public static final e51 c = new e51(new q31((byte) 3), am7.b);
    public final op5 a;
    public final long[] b;

    public z43(defpackage.rb9 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z43.<init>(rb9):void");
    }

    @Override
    public final int b(long j) {
        int b = xec.b(this.b, j, false);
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
        yye.f(z);
        return this.b[i];
    }

    @Override
    public final List l(long j) {
        int f = xec.f(this.b, j, false);
        if (f == -1) {
            mp5 mp5Var = op5.b;
            return rb9.e;
        }
        return (op5) this.a.get(f);
    }

    @Override
    public final int q() {
        return this.a.size();
    }
}
