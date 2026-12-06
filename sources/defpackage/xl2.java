package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
public final class xl2 implements Runnable {
    public final byte a = 0;
    public final boolean b;
    public final int c;
    public final long d;
    public final int e;
    public final Object f;
    public final Object h;
    public final Object n;

    public xl2(gm2 gm2Var, long j, dm2 dm2Var, int i, int i2, boolean z, et4 et4Var) {
        this.f = gm2Var;
        this.d = j;
        this.h = dm2Var;
        this.c = i;
        this.e = i2;
        this.b = z;
        this.n = et4Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl2.run():void");
    }

    public xl2(yw6 yw6Var, boolean z, ArrayList arrayList, int i, long j, int i2, Runnable runnable) {
        this.f = yw6Var;
        this.b = z;
        this.h = arrayList;
        this.c = i;
        this.d = j;
        this.e = i2;
        this.n = runnable;
    }

    public xl2(xv7 xv7Var, LongSparseIntArray longSparseIntArray, ArrayList arrayList, long j, int i, int i2, boolean z) {
        this.f = xv7Var;
        this.h = longSparseIntArray;
        this.n = arrayList;
        this.d = j;
        this.c = i;
        this.e = i2;
        this.b = z;
    }
}
