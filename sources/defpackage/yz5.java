package defpackage;

import android.graphics.Bitmap;
import android.os.Trace;
import java.util.ArrayDeque;
public final class yz5 extends nj0 {
    public final om0 N;
    public final te3 O;
    public final ArrayDeque P;
    public boolean Q;
    public boolean R;
    public xz5 S;
    public long T;
    public long U;
    public byte V;
    public int W;
    public cx4 X;
    public pm0 Y;
    public te3 Z;
    public wd4 a0;
    public Bitmap b0;
    public boolean c0;
    public qg1 d0;
    public qg1 e0;
    public int f0;
    public boolean g0;

    public yz5(om0 om0Var) {
        super(4);
        this.N = om0Var;
        this.O = new te3(0, 0);
        this.S = xz5.c;
        this.P = new ArrayDeque();
        this.U = -9223372036854775807L;
        this.T = -9223372036854775807L;
        this.V = (byte) 0;
        this.W = 1;
    }

    @Override
    public final void B(long j, long j2) {
        if (!this.R) {
            if (this.X == null) {
                ti4 ti4Var = this.c;
                ti4Var.k();
                te3 te3Var = this.O;
                te3Var.clear();
                int A = A(ti4Var, te3Var, 2);
                if (A == -5) {
                    cx4 cx4Var = (cx4) ti4Var.c;
                    cx4Var.getClass();
                    this.X = cx4Var;
                    this.g0 = true;
                } else if (A == -4) {
                    i4h.q(te3Var.isEndOfStream());
                    this.Q = true;
                    this.R = true;
                    return;
                } else {
                    return;
                }
            }
            if (this.Y == null) {
                M();
            }
            try {
                Trace.beginSection("drainAndFeedDecoder");
                do {
                } while (K(j));
                do {
                } while (L(j));
                Trace.endSection();
            } catch (ky5 e) {
                throw e(e, null, false, 4003);
            }
        }
    }

    @Override
    public final int G(cx4 cx4Var) {
        return om0.f(cx4Var);
    }

    public final boolean K(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz5.K(long):boolean");
    }

    public final boolean L(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz5.L(long):boolean");
    }

    public final void M() {
        if (!this.g0) {
            return;
        }
        cx4 cx4Var = this.X;
        cx4Var.getClass();
        int f = om0.f(cx4Var);
        if (f != de9.b(4, 0, 0, 0) && f != de9.b(3, 0, 0, 0)) {
            throw e(new Exception("Provided decoder factory can't create decoder for format."), this.X, false, 4005);
        }
        pm0 pm0Var = this.Y;
        if (pm0Var != null) {
            pm0Var.release();
        }
        this.Y = new pm0(this.N.a);
        this.g0 = false;
    }

    public final void N() {
        this.Z = null;
        this.V = (byte) 0;
        this.U = -9223372036854775807L;
        pm0 pm0Var = this.Y;
        if (pm0Var != null) {
            pm0Var.release();
            this.Y = null;
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.a0 = (wd4) obj;
    }

    @Override
    public final String i() {
        return "ImageRenderer";
    }

    @Override
    public final boolean l() {
        return this.R;
    }

    @Override
    public final boolean m() {
        int i = this.W;
        if (i != 3) {
            if (i != 0 || !this.c0) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void p() {
        this.X = null;
        this.S = xz5.c;
        this.P.clear();
        N();
    }

    @Override
    public final void r(boolean z, boolean z2) {
        this.W = z2 ? 1 : 0;
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        this.W = Math.min(this.W, 1);
        this.R = false;
        this.Q = false;
        this.b0 = null;
        this.d0 = null;
        this.e0 = null;
        this.c0 = false;
        this.Z = null;
        pm0 pm0Var = this.Y;
        if (pm0Var != null) {
            pm0Var.flush();
        }
        this.P.clear();
    }

    @Override
    public final void t() {
        N();
    }

    @Override
    public final void v() {
        N();
        this.W = Math.min(this.W, 1);
    }

    @Override
    public final void y(defpackage.cx4[] r5, long r6, long r8, defpackage.xc7 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz5.y(cx4[], long, long, xc7):void");
    }
}
