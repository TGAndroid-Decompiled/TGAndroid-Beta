package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;
public final class xs2 extends fs2 {
    public int d;
    public fr e;
    public TimeUnit f;

    public final ys2 u(ts2 ts2Var) {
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
            fr frVar = this.e;
            if (frVar == null) {
                final long j2 = this.d;
                frVar = new LongSupplier(j2) {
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
            ys2 ys2Var = new ys2(s, frVar, this.f, this.a);
            q(ts2Var, ys2Var);
            return ys2Var;
        }
        throw new IllegalStateException("ConfigTime " + s() + " without a unit");
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
