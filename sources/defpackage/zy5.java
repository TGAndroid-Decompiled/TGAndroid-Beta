package defpackage;

import android.graphics.Bitmap;
import android.os.Trace;
import java.util.ArrayDeque;
public final class zy5 extends qi0 {
    public final rl0 N;
    public final xd3 O;
    public final ArrayDeque P;
    public boolean Q;
    public boolean R;
    public yy5 S;
    public long T;
    public long U;
    public byte V;
    public int W;
    public ew4 X;
    public sl0 Y;
    public xd3 Z;
    public yc4 a0;
    public Bitmap b0;
    public boolean c0;
    public xf1 d0;
    public xf1 e0;
    public int f0;
    public boolean g0;

    public zy5(rl0 rl0Var) {
        super(4);
        this.N = rl0Var;
        this.O = new xd3(0, 0);
        this.S = yy5.c;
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
                bb4 bb4Var = this.c;
                bb4Var.b();
                xd3 xd3Var = this.O;
                xd3Var.clear();
                int A = A(bb4Var, xd3Var, 2);
                if (A == -5) {
                    ew4 ew4Var = (ew4) bb4Var.c;
                    ew4Var.getClass();
                    this.X = ew4Var;
                    this.g0 = true;
                } else if (A == -4) {
                    nif.q(xd3Var.isEndOfStream());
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
            } catch (mx5 e) {
                throw e(e, null, false, 4003);
            }
        }
    }

    @Override
    public final int G(ew4 ew4Var) {
        return rl0.c(ew4Var);
    }

    public final boolean K(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zy5.K(long):boolean");
    }

    public final boolean L(long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zy5.L(long):boolean");
    }

    public final void M() {
        if (!this.g0) {
            return;
        }
        ew4 ew4Var = this.X;
        ew4Var.getClass();
        int c = rl0.c(ew4Var);
        if (c != le9.c(4, 0, 0, 0) && c != le9.c(3, 0, 0, 0)) {
            throw e(new Exception("Provided decoder factory can't create decoder for format."), this.X, false, 4005);
        }
        sl0 sl0Var = this.Y;
        if (sl0Var != null) {
            sl0Var.release();
        }
        this.Y = new sl0(this.N.a);
        this.g0 = false;
    }

    public final void N() {
        this.Z = null;
        this.V = (byte) 0;
        this.U = -9223372036854775807L;
        sl0 sl0Var = this.Y;
        if (sl0Var != null) {
            sl0Var.release();
            this.Y = null;
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i == 15 || i != 23) {
            return;
        }
        this.a0 = (yc4) obj;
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
    public final void o() {
        this.X = null;
        this.S = yy5.c;
        this.P.clear();
        N();
    }

    @Override
    public final void q(boolean z, boolean z2) {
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
        sl0 sl0Var = this.Y;
        if (sl0Var != null) {
            sl0Var.flush();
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
    public final void y(defpackage.ew4[] r5, long r6, long r8, defpackage.sb7 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zy5.y(ew4[], long, long, sb7):void");
    }
}
