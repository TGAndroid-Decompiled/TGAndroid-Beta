package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;
public final class zqb extends fh0 implements Handler.Callback {
    public final q9f K;
    public final ya3 L;
    public u53 M;
    public final ic9 N;
    public boolean O;
    public byte P;
    public ljb Q;
    public qjb R;
    public rjb S;
    public rjb T;
    public int U;
    public final Handler V;
    public final u74 W;
    public final jl4 X;
    public boolean Y;
    public boolean Z;
    public kq4 a0;
    public long b0;
    public long c0;

    public zqb(u74 u74Var, Looper looper) {
        super(3);
        Handler handler;
        ic9 ic9Var = njb.A;
        this.W = u74Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = jhc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = ic9Var;
        this.K = new q9f((byte) 16);
        this.L = new ya3(1, 0);
        this.X = new jl4((byte) 3, false);
        this.c0 = -9223372036854775807L;
        this.b0 = -9223372036854775807L;
    }

    @Override
    public final void B(long r23, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zqb.B(long, long):void");
    }

    @Override
    public final int G(kq4 kq4Var) {
        int i;
        boolean equals = Objects.equals(kq4Var.t, "application/x-media3-cues");
        String str = kq4Var.t;
        if (!equals) {
            ic9 ic9Var = this.N;
            ic9Var.getClass();
            if (!((lof) ic9Var.b).i(kq4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                if (pj7.l(str)) {
                    return sw6.a(1, 0, 0, 0);
                }
                return sw6.a(0, 0, 0, 0);
            }
        }
        if (kq4Var.X == 0) {
            i = 4;
        } else {
            i = 2;
        }
        return sw6.a(i, 0, 0, 0);
    }

    public final void K() {
        boolean z;
        if (!Objects.equals(this.a0.t, "application/cea-608") && !Objects.equals(this.a0.t, "application/x-mp4-cea-608") && !Objects.equals(this.a0.t, "application/cea-708")) {
            z = false;
        } else {
            z = true;
        }
        String str = this.a0.t;
        if (z) {
            return;
        }
        qmb.g(b5f.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        nr5 nr5Var = pr5.b;
        t53 t53Var = new t53(N(this.b0), ce9.e);
        Handler handler = this.V;
        if (handler != null) {
            handler.obtainMessage(1, t53Var).sendToTarget();
        } else {
            P(t53Var);
        }
    }

    public final long M() {
        if (this.U == -1) {
            return Long.MAX_VALUE;
        }
        this.S.getClass();
        if (this.U >= this.S.y()) {
            return Long.MAX_VALUE;
        }
        return this.S.u(this.U);
    }

    public final long N(long j) {
        boolean z;
        if (j != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        x1f.p(z);
        return j - this.w;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zqb.O():void");
    }

    public final void P(t53 t53Var) {
        ce9 ce9Var = t53Var.a;
        u74 u74Var = this.W;
        u74Var.a.m.e(27, new pv3(ce9Var, (byte) 14));
        z74 z74Var = u74Var.a;
        z74Var.e0 = t53Var;
        z74Var.m.e(27, new pv3(t53Var, (byte) 11));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        rjb rjbVar = this.S;
        if (rjbVar != null) {
            rjbVar.release();
            this.S = null;
        }
        rjb rjbVar2 = this.T;
        if (rjbVar2 != null) {
            rjbVar2.release();
            this.T = null;
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((t53) message.obj);
            return true;
        }
        qmb.c();
        return false;
    }

    @Override
    public final String l() {
        return "TextRenderer";
    }

    @Override
    public final boolean n() {
        return this.Z;
    }

    @Override
    public final boolean o() {
        kq4 kq4Var = this.a0;
        if (kq4Var != null) {
            if (Objects.equals(kq4Var.t, "application/x-media3-cues")) {
                u53 u53Var = this.M;
                u53Var.getClass();
                if (u53Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        tx9 tx9Var = this.r;
                        tx9Var.getClass();
                        tx9Var.g();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else if (!this.Z) {
                if (this.Y) {
                    rjb rjbVar = this.S;
                    long j = this.b0;
                    if (rjbVar == null || rjbVar.y() <= 0 || rjbVar.u(rjbVar.y() - 1) <= j) {
                        rjb rjbVar2 = this.T;
                        long j2 = this.b0;
                        if ((rjbVar2 == null || rjbVar2.y() <= 0 || rjbVar2.u(rjbVar2.y() - 1) <= j2) && this.R != null) {
                            return false;
                        }
                    }
                }
            } else {
                return false;
            }
        }
        return true;
    }

    @Override
    public final void q() {
        this.a0 = null;
        this.c0 = -9223372036854775807L;
        L();
        this.b0 = -9223372036854775807L;
        if (this.Q != null) {
            Q();
            ljb ljbVar = this.Q;
            ljbVar.getClass();
            ljbVar.release();
            this.Q = null;
            this.P = (byte) 0;
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        this.b0 = j;
        u53 u53Var = this.M;
        if (u53Var != null) {
            u53Var.clear();
        }
        L();
        this.Y = false;
        this.Z = false;
        this.c0 = -9223372036854775807L;
        kq4 kq4Var = this.a0;
        if (kq4Var != null && !Objects.equals(kq4Var.t, "application/x-media3-cues")) {
            if (this.P != 0) {
                Q();
                ljb ljbVar = this.Q;
                ljbVar.getClass();
                ljbVar.release();
                this.Q = null;
                this.P = (byte) 0;
                O();
                return;
            }
            Q();
            ljb ljbVar2 = this.Q;
            ljbVar2.getClass();
            ljbVar2.flush();
            ljbVar2.a(this.x);
        }
    }

    @Override
    public final void y(kq4[] kq4VarArr, long j, long j2, z27 z27Var) {
        u53 im4Var;
        kq4 kq4Var = kq4VarArr[0];
        this.a0 = kq4Var;
        if (!Objects.equals(kq4Var.t, "application/x-media3-cues")) {
            K();
            if (this.Q != null) {
                this.P = (byte) 1;
                return;
            } else {
                O();
                return;
            }
        }
        if (this.a0.U == 1) {
            im4Var = new j67();
        } else {
            im4Var = new im4((byte) 1);
        }
        this.M = im4Var;
    }
}
