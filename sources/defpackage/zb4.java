package defpackage;

import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import java.util.ArrayList;
public final class zb4 extends yb4 {
    public final p97 Z;
    public final int a0;
    public final ArrayList b0;
    public final long c0;
    public final LogSessionId d0;
    public int e0;
    public long f0;

    public zb4(p97 p97Var, int i, mk2 mk2Var, my myVar, LogSessionId logSessionId, int i2) {
        super(2, mk2Var, myVar);
        this.Z = p97Var;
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
        we3 we3Var = this.P;
        if (we3Var.g(false)) {
            bufferInfo = we3Var.a;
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
    public final void M(defpackage.ew4 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zb4.M(ew4):void");
    }

    @Override
    public final void N(xd3 xd3Var) {
        long j = this.L;
        o9a o9aVar = this.r;
        o9aVar.getClass();
        boolean z = true;
        z = ((o9aVar.a() & 1) == 0 || j == -9223372036854775807L || xd3Var.e - this.w < j) ? false : false;
        long j2 = xd3Var.e;
        if (j2 >= this.x && !z) {
            return;
        }
        this.b0.add(Long.valueOf(j2));
    }

    @Override
    public final ew4 P(ew4 ew4Var) {
        if (this.a0 == 3 && rp2.h(ew4Var.L)) {
            dw4 a = ew4Var.a();
            a.K = rp2.h;
            return new ew4(a);
        }
        return ew4Var;
    }

    @Override
    public final ew4 Q(ew4 ew4Var) {
        rp2 rp2Var = ew4Var.L;
        if (rp2Var == null || !rp2Var.f()) {
            rp2Var = rp2.h;
        }
        if (this.a0 == 1 && rp2.h(rp2Var)) {
            rp2Var = rp2.h;
        }
        dw4 a = ew4Var.a();
        a.K = rp2Var;
        return new ew4(a);
    }

    @Override
    public final boolean T(xd3 xd3Var) {
        if (!xd3Var.isEndOfStream()) {
            xd3Var.c.getClass();
            if (this.P == null) {
                xd3Var.e -= this.N;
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
    public final void O(ew4 ew4Var) {
    }
}
