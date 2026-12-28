package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import j$.util.Objects;
import java.io.IOException;
public final class xge extends ui0 implements Handler.Callback {
    public final dm5 N;
    public final wb3 O;
    public l63 P;
    public final x6b Q;
    public boolean R;
    public byte S;
    public omb T;
    public tmb U;
    public umb V;
    public umb W;
    public int X;
    public final Handler Y;
    public final y94 Z;
    public final dy3 a0;
    public boolean b0;
    public boolean c0;
    public dt4 d0;
    public long e0;
    public long f0;

    public xge(y94 y94Var, Looper looper) {
        super(3);
        Handler handler;
        x6b x6bVar = qmb.D;
        this.Z = y94Var;
        if (looper == null) {
            handler = null;
        } else {
            String str = t7f.a;
            handler = new Handler(looper, this);
        }
        this.Y = handler;
        this.Q = x6bVar;
        this.N = new dm5((byte) 17);
        this.O = new wb3(1, 0);
        this.a0 = new dy3((byte) 9, false);
        this.f0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
    }

    @Override
    public final void B(long r23, long r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xge.B(long, long):void");
    }

    @Override
    public final int G(dt4 dt4Var) {
        int i;
        boolean equals = Objects.equals(dt4Var.t, "application/x-media3-cues");
        String str = dt4Var.t;
        if (!equals) {
            x6b x6bVar = this.Q;
            x6bVar.getClass();
            if (!((egi) x6bVar.b).h(dt4Var) && !Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                if (sm7.l(str)) {
                    return g59.b(1, 0, 0, 0);
                }
                return g59.b(0, 0, 0, 0);
            }
        }
        if (dt4Var.X == 0) {
            i = 4;
        } else {
            i = 2;
        }
        return g59.b(i, 0, 0, 0);
    }

    public final void K() {
        boolean z;
        if (!Objects.equals(this.d0.t, "application/cea-608") && !Objects.equals(this.d0.t, "application/x-mp4-cea-608") && !Objects.equals(this.d0.t, "application/cea-708")) {
            z = false;
        } else {
            z = true;
        }
        String str = this.d0.t;
        if (z) {
            return;
        }
        vce.b(yxh.a("Legacy decoding is disabled, can't handle %s samples (expected %s).", str, "application/x-media3-cues"));
    }

    public final void L() {
        xr4 xr4Var = dv5.b;
        k63 k63Var = new k63(N(this.e0), oh9.e);
        Handler handler = this.Y;
        if (handler != null) {
            handler.obtainMessage(1, k63Var).sendToTarget();
        } else {
            P(k63Var);
        }
    }

    public final long M() {
        if (this.X == -1) {
            return Long.MAX_VALUE;
        }
        this.V.getClass();
        if (this.X >= this.V.n0()) {
            return Long.MAX_VALUE;
        }
        return this.V.G(this.X);
    }

    public final long N(long j) {
        boolean z;
        if (j != -9223372036854775807L) {
            z = true;
        } else {
            z = false;
        }
        evh.q(z);
        return j - this.w;
    }

    public final void O() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xge.O():void");
    }

    public final void P(k63 k63Var) {
        oh9 oh9Var = k63Var.a;
        y94 y94Var = this.Z;
        y94Var.a.m.e(27, new tu3(oh9Var, (byte) 16));
        ea4 ea4Var = y94Var.a;
        ea4Var.e0 = k63Var;
        ea4Var.m.e(27, new tu3(k63Var, (byte) 13));
    }

    public final void Q() {
        this.U = null;
        this.X = -1;
        umb umbVar = this.V;
        if (umbVar != null) {
            umbVar.release();
            this.V = null;
        }
        umb umbVar2 = this.W;
        if (umbVar2 != null) {
            umbVar2.release();
            this.W = null;
        }
    }

    @Override
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            P((k63) message.obj);
            return true;
        }
        vce.a();
        return false;
    }

    @Override
    public final String i() {
        return "TextRenderer";
    }

    @Override
    public final boolean l() {
        return this.c0;
    }

    @Override
    public final boolean m() {
        dt4 dt4Var = this.d0;
        if (dt4Var != null) {
            if (Objects.equals(dt4Var.t, "application/x-media3-cues")) {
                l63 l63Var = this.P;
                l63Var.getClass();
                if (l63Var.f(this.e0) == Long.MIN_VALUE) {
                    try {
                        f1a f1aVar = this.r;
                        f1aVar.getClass();
                        f1aVar.e();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else if (!this.c0) {
                if (this.b0) {
                    umb umbVar = this.V;
                    long j = this.e0;
                    if (umbVar == null || umbVar.n0() <= 0 || umbVar.G(umbVar.n0() - 1) <= j) {
                        umb umbVar2 = this.W;
                        long j2 = this.e0;
                        if ((umbVar2 == null || umbVar2.n0() <= 0 || umbVar2.G(umbVar2.n0() - 1) <= j2) && this.U != null) {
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
    public final void p() {
        this.d0 = null;
        this.f0 = -9223372036854775807L;
        L();
        this.e0 = -9223372036854775807L;
        if (this.T != null) {
            Q();
            omb ombVar = this.T;
            ombVar.getClass();
            ombVar.release();
            this.T = null;
            this.S = (byte) 0;
        }
    }

    @Override
    public final void r(long j, boolean z, boolean z2) {
        this.e0 = j;
        l63 l63Var = this.P;
        if (l63Var != null) {
            l63Var.clear();
        }
        L();
        this.b0 = false;
        this.c0 = false;
        this.f0 = -9223372036854775807L;
        dt4 dt4Var = this.d0;
        if (dt4Var != null && !Objects.equals(dt4Var.t, "application/x-media3-cues")) {
            if (this.S != 0) {
                Q();
                omb ombVar = this.T;
                ombVar.getClass();
                ombVar.release();
                this.T = null;
                this.S = (byte) 0;
                O();
                return;
            }
            Q();
            omb ombVar2 = this.T;
            ombVar2.getClass();
            ombVar2.flush();
            ombVar2.a(this.x);
        }
    }

    @Override
    public final void y(dt4[] dt4VarArr, long j, long j2, a67 a67Var) {
        l63 q19Var;
        dt4 dt4Var = dt4VarArr[0];
        this.d0 = dt4Var;
        if (!Objects.equals(dt4Var.t, "application/x-media3-cues")) {
            K();
            if (this.T != null) {
                this.S = (byte) 1;
                return;
            } else {
                O();
                return;
            }
        }
        if (this.d0.U == 1) {
            q19Var = new i97();
        } else {
            q19Var = new q19();
        }
        this.P = q19Var;
    }
}
