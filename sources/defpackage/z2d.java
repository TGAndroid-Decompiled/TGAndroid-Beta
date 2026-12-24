package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.metrics.LogSessionId;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.Executor;
public final class z2d extends xaa {
    public final y2d e;
    public final q0d f;
    public final bf3 g;
    public volatile long h;
    public long i;
    public boolean j;

    public z2d(Context context, ix4 ix4Var, unc uncVar, wuf wufVar, List list, final yj3 yj3Var, fp2 fp2Var, by7 by7Var, jzb jzbVar, rq2 rq2Var, long j, boolean z, zq9 zq9Var, LogSessionId logSessionId) {
        super(ix4Var, by7Var);
        tq2 tq2Var;
        m1d m1dVar;
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        tq2 tq2Var2 = ix4Var.L;
        tq2Var2.getClass();
        if (Objects.equals(ix4Var.t, "image/jpeg_r") && tq2Var2.c == 2) {
            tq2Var = new tq2(6, 1, 7, null, -1, -1);
        } else {
            int i = tq2Var2.c;
            if (i != 2 && i != 10) {
                tq2Var = tq2Var2;
            } else {
                tq2Var = tq2.h;
            }
        }
        hx4 a = ix4Var.a();
        a.K = tq2Var;
        q0d q0dVar = new q0d(fp2Var, new ix4(a), zq9Var, ((s16) by7Var.b.a).a(2), uncVar, rq2Var, logSessionId);
        this.f = q0dVar;
        this.g = new bf3(0, 0);
        if (q0dVar.h == 2 && tq2.h(tq2Var2)) {
            tq2Var = tq2.h;
        }
        tq2 tq2Var3 = tq2Var;
        try {
            if (z) {
                m1dVar = new ex7(yj3Var);
            } else {
                m1dVar = new m1d(yj3Var) {
                    public final c1d a;

                    {
                        this.a = yj3Var;
                    }

                    @Override
                    public final o1d a(Context context2, tq2 tq2Var4, n1d n1dVar, Executor executor, long j2, boolean z2) {
                        return new r5b(context2, this.a, tq2Var4, n1dVar, executor, z2);
                    }
                };
            }
            y2d y2dVar = new y2d(this, context, m1dVar, tq2Var3, wufVar, list, jzbVar, j, true);
            this.e = y2dVar;
            y2dVar.a.e();
        } catch (v0d e) {
            throw xe4.e(e);
        }
    }

    @Override
    public final uh5 j(q14 q14Var, ix4 ix4Var, int i) {
        try {
            y2d y2dVar = this.e;
            o1d o1dVar = y2dVar.a;
            o1dVar.i(i);
            return new o0d(o1dVar, i, y2dVar.e);
        } catch (v0d e) {
            throw xe4.e(e);
        }
    }

    @Override
    public final bf3 k() {
        ByteBuffer byteBuffer;
        bf3 bf3Var = this.g;
        q0d q0dVar = this.f;
        MediaCodec.BufferInfo bufferInfo = null;
        if (q0dVar.k != null) {
            byteBuffer = q0dVar.k.d();
        } else {
            byteBuffer = null;
        }
        bf3Var.c = byteBuffer;
        if (this.g.c == null) {
            return null;
        }
        q0d q0dVar2 = this.f;
        if (q0dVar2.k != null) {
            zf3 zf3Var = q0dVar2.k;
            if (zf3Var.g(false)) {
                bufferInfo = zf3Var.a;
            }
        }
        bufferInfo.getClass();
        if (bufferInfo.presentationTimeUs == 0 && this.e.a.o() == this.j && this.h != -9223372036854775807L && bufferInfo.size > 0) {
            bufferInfo.presentationTimeUs = this.h;
        }
        bf3 bf3Var2 = this.g;
        bf3Var2.e = bufferInfo.presentationTimeUs;
        bf3Var2.setFlags(bufferInfo.flags);
        this.i = bufferInfo.presentationTimeUs;
        return this.g;
    }

    @Override
    public final ix4 l() {
        q0d q0dVar = this.f;
        if (q0dVar.k == null) {
            return null;
        }
        zf3 zf3Var = q0dVar.k;
        zf3Var.g(false);
        ix4 ix4Var = zf3Var.j;
        if (ix4Var != null && q0dVar.l != 0) {
            hx4 a = ix4Var.a();
            a.F = q0dVar.l;
            return new ix4(a);
        }
        return ix4Var;
    }

    @Override
    public final boolean m() {
        boolean z;
        boolean z2;
        q0d q0dVar = this.f;
        if (q0dVar.k == null || !q0dVar.k.e()) {
            y2d y2dVar = this.e;
            if (y2dVar.d) {
                z2 = false;
            } else {
                if (y2dVar.h.h != -9223372036854775807L) {
                    z = true;
                } else {
                    z = false;
                }
                synchronized (y2dVar.b) {
                    if (y2dVar.f == 0 && z) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
            }
            if (!z2) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final void o() {
        this.e.a.release();
        q0d q0dVar = this.f;
        if (q0dVar.k != null) {
            q0dVar.k.i();
        }
        q0dVar.m = true;
    }

    @Override
    public final void p() {
        boolean z;
        if (this.i == 0) {
            this.j = true;
        }
        q0d q0dVar = this.f;
        if (q0dVar.k != null) {
            q0dVar.k.j();
        }
        y2d y2dVar = this.e;
        if (!y2dVar.d) {
            synchronized (y2dVar.b) {
                if (y2dVar.f > 0) {
                    z = true;
                } else {
                    z = false;
                }
                alf.q(z);
                y2dVar.f--;
            }
            y2dVar.b();
        }
    }
}
