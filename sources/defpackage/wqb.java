package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;
public final class wqb extends fh0 implements Handler.Callback {
    public final n9f K;
    public final ya3 L;
    public u53 M;
    public final fc9 N;
    public boolean O;
    public byte P;
    public ijb Q;
    public njb R;
    public ojb S;
    public ojb T;
    public int U;
    public final Handler V;
    public final t74 W;
    public final jl4 X;
    public boolean Y;
    public boolean Z;
    public jq4 a0;
    public long b0;
    public long c0;

    public wqb(t74 t74Var, Looper looper) {
        super(3);
        Handler handler;
        fc9 fc9Var = kjb.A;
        this.W = t74Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = ghc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = fc9Var;
        this.K = new n9f((byte) 16);
        this.L = new ya3(1, 0);
        this.X = new jl4((byte) 3, false);
        this.c0 = -9223372036854775807L;
        this.b0 = -9223372036854775807L;
    }

    @Override
    public final void B(long r23, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wqb.B(long, long):void");
    }

    @Override
    public final int G(jq4 jq4Var) {
        int i;
        boolean equals = Objects.equals(jq4Var.t, "application/x-media3-cues");
        String str = jq4Var.t;
        if (!equals) {
            fc9 fc9Var = this.N;
            fc9Var.getClass();
            if (!((iof) fc9Var.b).i(jq4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                if (oj7.l(str)) {
                    return rw6.a(1, 0, 0, 0);
                }
                return rw6.a(0, 0, 0, 0);
            }
        }
        if (jq4Var.X == 0) {
            i = 4;
        } else {
            i = 2;
        }
        return rw6.a(i, 0, 0, 0);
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
        nmb.g(y4f.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        mr5 mr5Var = or5.b;
        t53 t53Var = new t53(N(this.b0), zd9.e);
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
        u1f.p(z);
        return j - this.w;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wqb.O():void");
    }

    public final void P(t53 t53Var) {
        zd9 zd9Var = t53Var.a;
        t74 t74Var = this.W;
        t74Var.a.m.e(27, new ov3(zd9Var, (byte) 14));
        y74 y74Var = t74Var.a;
        y74Var.e0 = t53Var;
        y74Var.m.e(27, new ov3(t53Var, (byte) 11));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        ojb ojbVar = this.S;
        if (ojbVar != null) {
            ojbVar.release();
            this.S = null;
        }
        ojb ojbVar2 = this.T;
        if (ojbVar2 != null) {
            ojbVar2.release();
            this.T = null;
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((t53) message.obj);
            return true;
        }
        nmb.c();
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
        jq4 jq4Var = this.a0;
        if (jq4Var != null) {
            if (Objects.equals(jq4Var.t, "application/x-media3-cues")) {
                u53 u53Var = this.M;
                u53Var.getClass();
                if (u53Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        qx9 qx9Var = this.r;
                        qx9Var.getClass();
                        qx9Var.g();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else if (!this.Z) {
                if (this.Y) {
                    ojb ojbVar = this.S;
                    long j = this.b0;
                    if (ojbVar == null || ojbVar.y() <= 0 || ojbVar.u(ojbVar.y() - 1) <= j) {
                        ojb ojbVar2 = this.T;
                        long j2 = this.b0;
                        if ((ojbVar2 == null || ojbVar2.y() <= 0 || ojbVar2.u(ojbVar2.y() - 1) <= j2) && this.R != null) {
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
            ijb ijbVar = this.Q;
            ijbVar.getClass();
            ijbVar.release();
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
        jq4 jq4Var = this.a0;
        if (jq4Var != null && !Objects.equals(jq4Var.t, "application/x-media3-cues")) {
            if (this.P != 0) {
                Q();
                ijb ijbVar = this.Q;
                ijbVar.getClass();
                ijbVar.release();
                this.Q = null;
                this.P = (byte) 0;
                O();
                return;
            }
            Q();
            ijb ijbVar2 = this.Q;
            ijbVar2.getClass();
            ijbVar2.flush();
            ijbVar2.a(this.x);
        }
    }

    @Override
    public final void y(jq4[] jq4VarArr, long j, long j2, y27 y27Var) {
        u53 hm4Var;
        jq4 jq4Var = jq4VarArr[0];
        this.a0 = jq4Var;
        if (!Objects.equals(jq4Var.t, "application/x-media3-cues")) {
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
            hm4Var = new i67();
        } else {
            hm4Var = new hm4((byte) 1);
        }
        this.M = hm4Var;
    }
}
