package defpackage;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import java.util.ArrayList;
public final class yc4 extends xc4 {
    public final ta7 Z;
    public final int a0;
    public final ArrayList b0;
    public final long c0;
    public final LogSessionId d0;
    public int e0;
    public long f0;

    public yc4(ta7 ta7Var, int i, gl2 gl2Var, kz kzVar, LogSessionId logSessionId, int i2) {
        super(2, gl2Var, kzVar);
        this.Z = ta7Var;
        this.a0 = i;
        this.d0 = logSessionId;
        this.b0 = new ArrayList();
        this.e0 = -1;
        this.f0 = -9223372036854775807L;
        this.c0 = i2 != -2147483647 ? 1000000 / i2 : -9223372036854775807L;
    }

    @Override
    public final boolean L() {
        MediaCodec.BufferInfo bufferInfo;
        long j;
        if (this.P.e()) {
            this.O.f();
            this.Q = true;
            return false;
        }
        rf3 rf3Var = this.P;
        if (rf3Var.g(false)) {
            bufferInfo = rf3Var.a;
        } else {
            bufferInfo = null;
        }
        if (bufferInfo != null) {
            long j2 = bufferInfo.presentationTimeUs;
            long j3 = j2 - this.N;
            if (j3 >= 0) {
                ArrayList arrayList = this.b0;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    if (((Long) arrayList.get(i)).longValue() == j2) {
                        arrayList.remove(i);
                    }
                }
                long j4 = this.f0;
                long j5 = this.c0;
                if (j5 != -9223372036854775807L && j4 != -9223372036854775807L && j3 < j4) {
                    this.P.j();
                    return true;
                } else if (this.O.d() != this.e0 && this.O.h(j3)) {
                    this.P.k(j3, true);
                    if (j5 != -9223372036854775807L) {
                        long j6 = this.f0;
                        if (j6 == -9223372036854775807L) {
                            j = j3 + j5;
                        } else {
                            j = j6 + j5;
                        }
                        this.f0 = j;
                    }
                    return true;
                }
            }
            this.P.j();
            return true;
        }
        return false;
    }

    @Override
    public final void M(defpackage.cx4 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc4.M(cx4):void");
    }

    @Override
    public final void N(te3 te3Var) {
        long j = this.L;
        uaa uaaVar = this.r;
        uaaVar.getClass();
        boolean z = true;
        z = ((uaaVar.a() & 1) == 0 || j == -9223372036854775807L || te3Var.e - this.w < j) ? false : false;
        long j2 = te3Var.e;
        if (j2 >= this.x && !z) {
            return;
        }
        this.b0.add(Long.valueOf(j2));
    }

    @Override
    public final cx4 P(cx4 cx4Var) {
        if (this.a0 == 3 && lq2.h(cx4Var.L)) {
            bx4 a = cx4Var.a();
            a.K = lq2.h;
            return new cx4(a);
        }
        return cx4Var;
    }

    @Override
    public final cx4 Q(cx4 cx4Var) {
        lq2 lq2Var = cx4Var.L;
        if (lq2Var == null || !lq2Var.f()) {
            lq2Var = lq2.h;
        }
        if (this.a0 == 1 && lq2.h(lq2Var)) {
            lq2Var = lq2.h;
        }
        bx4 a = cx4Var.a();
        a.K = lq2Var;
        return new cx4(a);
    }

    @Override
    public final boolean T(te3 te3Var) {
        if (!te3Var.isEndOfStream()) {
            te3Var.c.getClass();
            if (this.P == null) {
                te3Var.e -= this.N;
            }
        }
        return false;
    }

    @Override
    public final long g(long j, long j2) {
        if (this.n == 1) {
            return 1000000L;
        }
        int i = this.e0;
        if (i == -1) {
            return 10000L;
        }
        return i * 2000;
    }

    @Override
    public final String i() {
        return "ExoAssetLoaderVideoRenderer";
    }

    @Override
    public final void O(cx4 cx4Var) {
    }
}
