package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;
public final class xob extends vh0 implements Handler.Callback {
    public final i7f K;
    public final ab3 L;
    public v53 M;
    public final dr8 N;
    public boolean O;
    public byte P;
    public jhb Q;
    public ohb R;
    public phb S;
    public phb T;
    public int U;
    public final Handler V;
    public final q74 W;
    public final pk4 X;
    public boolean Y;
    public boolean Z;
    public np4 a0;
    public long b0;
    public long c0;

    public xob(q74 q74Var, Looper looper) {
        super(3);
        Handler handler;
        dr8 dr8Var = lhb.A;
        this.W = q74Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = ifc.a;
            handler = new Handler(looper, this);
        }
        this.V = handler;
        this.N = dr8Var;
        this.K = new i7f((byte) 16);
        this.L = new ab3(1, 0);
        this.X = new pk4((byte) 3, false);
        this.c0 = -9223372036854775807L;
        this.b0 = -9223372036854775807L;
    }

    @Override
    public final void B(long r23, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xob.B(long, long):void");
    }

    @Override
    public final int G(np4 np4Var) {
        int i;
        boolean equals = Objects.equals(np4Var.t, "application/x-media3-cues");
        String str = np4Var.t;
        if (!equals) {
            dr8 dr8Var = this.N;
            dr8Var.getClass();
            if (!((dmf) dr8Var.b).j(np4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                if (hi7.l(str)) {
                    return ow6.a(1, 0, 0, 0);
                }
                return ow6.a(0, 0, 0, 0);
            }
        }
        if (np4Var.X == 0) {
            i = 4;
        } else {
            i = 2;
        }
        return ow6.a(i, 0, 0, 0);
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
        okb.g(p2f.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        iq5 iq5Var = kq5.b;
        u53 u53Var = new u53(N(this.b0), bc9.e);
        Handler handler = this.V;
        if (handler != null) {
            handler.obtainMessage(1, u53Var).sendToTarget();
        } else {
            P(u53Var);
        }
    }

    public final long M() {
        if (this.U == -1) {
            return Long.MAX_VALUE;
        }
        this.S.getClass();
        if (this.U >= this.S.q()) {
            return Long.MAX_VALUE;
        }
        return this.S.i(this.U);
    }

    public final long N(long j) {
        boolean z;
        if (j != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        kze.p(z);
        return j - this.w;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xob.O():void");
    }

    public final void P(u53 u53Var) {
        bc9 bc9Var = u53Var.a;
        q74 q74Var = this.W;
        q74Var.a.m.e(27, new ks3(bc9Var, (byte) 16));
        v74 v74Var = q74Var.a;
        v74Var.e0 = u53Var;
        v74Var.m.e(27, new ks3(u53Var, (byte) 13));
    }

    public final void Q() {
        this.R = null;
        this.U = -1;
        phb phbVar = this.S;
        if (phbVar != null) {
            phbVar.release();
            this.S = null;
        }
        phb phbVar2 = this.T;
        if (phbVar2 != null) {
            phbVar2.release();
            this.T = null;
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((u53) message.obj);
            return true;
        }
        okb.c();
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
        np4 np4Var = this.a0;
        if (np4Var != null) {
            if (Objects.equals(np4Var.t, "application/x-media3-cues")) {
                v53 v53Var = this.M;
                v53Var.getClass();
                if (v53Var.a(this.b0) == Long.MIN_VALUE) {
                    try {
                        tv9 tv9Var = this.r;
                        tv9Var.getClass();
                        tv9Var.g();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else if (!this.Z) {
                if (this.Y) {
                    phb phbVar = this.S;
                    long j = this.b0;
                    if (phbVar == null || phbVar.q() <= 0 || phbVar.i(phbVar.q() - 1) <= j) {
                        phb phbVar2 = this.T;
                        long j2 = this.b0;
                        if ((phbVar2 == null || phbVar2.q() <= 0 || phbVar2.i(phbVar2.q() - 1) <= j2) && this.R != null) {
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
            jhb jhbVar = this.Q;
            jhbVar.getClass();
            jhbVar.release();
            this.Q = null;
            this.P = (byte) 0;
        }
    }

    @Override
    public final void s(long j, boolean z, boolean z2) {
        this.b0 = j;
        v53 v53Var = this.M;
        if (v53Var != null) {
            v53Var.clear();
        }
        L();
        this.Y = false;
        this.Z = false;
        this.c0 = -9223372036854775807L;
        np4 np4Var = this.a0;
        if (np4Var != null && !Objects.equals(np4Var.t, "application/x-media3-cues")) {
            if (this.P != 0) {
                Q();
                jhb jhbVar = this.Q;
                jhbVar.getClass();
                jhbVar.release();
                this.Q = null;
                this.P = (byte) 0;
                O();
                return;
            }
            Q();
            jhb jhbVar2 = this.Q;
            jhbVar2.getClass();
            jhbVar2.flush();
            jhbVar2.a(this.x);
        }
    }

    @Override
    public final void y(np4[] np4VarArr, long j, long j2, s17 s17Var) {
        v53 rd9Var;
        np4 np4Var = np4VarArr[0];
        this.a0 = np4Var;
        if (!Objects.equals(np4Var.t, "application/x-media3-cues")) {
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
            rd9Var = new c57();
        } else {
            rd9Var = new rd9((byte) 0);
        }
        this.M = rd9Var;
    }
}
