package defpackage;

import java.util.concurrent.TimeUnit;
public abstract class wme {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = kt3.d;
        int i2 = mt3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = kt3.d;
        int i2 = mt3.a;
        return j2;
    }

    public static final long c(int i, ot3 ot3Var) {
        if (ot3Var.compareTo(ot3.SECONDS) <= 0) {
            return b(TimeUnit.NANOSECONDS.convert(i, ot3Var.a));
        }
        return d(i, ot3Var);
    }

    public static final long d(long r5, defpackage.ot3 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wme.d(long, ot3):long");
    }
}
