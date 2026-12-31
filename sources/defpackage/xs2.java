package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;
public final class xs2 extends is2 {
    public int d;
    public ts e;
    public TimeUnit f;

    public final ys2 u(oh2 oh2Var) {
        boolean z;
        if (this.e == null) {
            long j = this.d;
            if (j >= 0 && j <= Long.MAX_VALUE) {
                z = true;
            } else {
                z = false;
            }
            r(z, Long.valueOf(j));
        }
        if (this.f != null) {
            String s = s();
            ts tsVar = this.e;
            if (tsVar == null) {
                final long j2 = this.d;
                tsVar = new LongSupplier(j2) {
                    public final int a;

                    {
                        this.a = (int) j2;
                    }

                    @Override
                    public final long getAsLong() {
                        return this.a;
                    }
                };
            }
            ys2 ys2Var = new ys2(s, tsVar, this.f, this.a);
            q(oh2Var, ys2Var);
            return ys2Var;
        }
        throw new IllegalStateException("ConfigTime " + s() + " without a unit");
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
