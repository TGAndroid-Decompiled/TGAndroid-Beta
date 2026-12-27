package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
public final class ya7 extends Handler {
    public boolean a;
    public boolean b;
    public final ab7 c;

    public ya7(ab7 ab7Var, Looper looper) {
        super(looper);
        this.c = ab7Var;
        this.a = true;
        this.b = true;
    }

    public final void a(boolean z, boolean z2) {
        boolean z3;
        boolean z4 = false;
        if (this.a && z) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.a = z3;
        if (this.b && z2) {
            z4 = true;
        }
        this.b = z4;
        if (!hasMessages(1)) {
            sendEmptyMessage(1);
        }
    }

    @Override
    public final void handleMessage(Message message) {
        ab7 ab7Var;
        boolean z;
        t06 t06Var;
        pu puVar;
        int i;
        z97 z97Var;
        boolean z2;
        g6e g6eVar;
        boolean z3;
        int i2;
        vw8 vw8Var;
        awd awdVar;
        g6e g6eVar2;
        ab7 ab7Var2 = this.c;
        uc7 uc7Var = ab7Var2.g;
        boolean z4 = true;
        if (message.what == 1) {
            gx8 gx8Var = ab7Var2.s;
            ab7Var2.t();
            awd T0 = ab7Var2.t.T0();
            ab7Var2.t();
            gx8 c = gx8Var.c(T0, ab7Var2.t.R0(), ab7Var2.s.k);
            ab7Var2.s = c;
            boolean z5 = this.a;
            boolean z6 = this.b;
            gx8 b0 = uc7Var.b0(c);
            ta7 ta7Var = uc7Var.b;
            gx8 a0 = uc7Var.a0(b0);
            g6e g6eVar3 = a0.F;
            awd awdVar2 = a0.j;
            t06 K = ta7Var.K();
            pu puVar2 = (pu) ta7Var.c;
            int i3 = 0;
            while (i3 < K.size()) {
                z97 z97Var2 = (z97) K.get(i3);
                try {
                    if (!ta7Var.a0(z97Var2)) {
                        ab7Var = ab7Var2;
                        z = z5;
                        t06Var = K;
                        puVar = puVar2;
                        i = i3;
                    } else {
                        ta7Var.L0();
                        lx2 lx2Var = (lx2) puVar2.get(z97Var2);
                        lx2Var.getClass();
                        awd awdVar3 = lx2Var.h;
                        ta7Var.L0();
                        lx2 lx2Var2 = (lx2) puVar2.get(z97Var2);
                        lx2Var2.getClass();
                        g6e g6eVar4 = lx2Var2.i;
                        if (z5 && awdVar2.equals(awdVar3)) {
                            z2 = z4;
                        } else {
                            z2 = false;
                        }
                        if (z6 && g6eVar3.equals(g6eVar4)) {
                            g6eVar = g6eVar4;
                            z3 = z4;
                        } else {
                            g6eVar = g6eVar4;
                            z3 = false;
                        }
                        m11 T = ta7Var.T(z97Var2);
                        if (T != null) {
                            i2 = T.d();
                        } else if (!ab7Var2.g(z97Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                        ta7Var.L0();
                        lx2 lx2Var3 = (lx2) puVar2.get(z97Var2);
                        ta7Var.L0();
                        lx2 lx2Var4 = (lx2) puVar2.get(z97Var2);
                        ta7Var.L0();
                        lx2 lx2Var5 = (lx2) puVar2.get(z97Var2);
                        if (lx2Var5 != null) {
                            vw8Var = lx2Var5.e;
                        } else {
                            vw8Var = null;
                        }
                        ab7Var2.t();
                        vw8 a = l1h.a(vw8Var, ab7Var2.t.q());
                        t06Var = K;
                        try {
                            y97 y97Var = z97Var2.e;
                            y97Var.getClass();
                            z = z5;
                            z97Var = z97Var2;
                            boolean z7 = z2;
                            ab7Var = ab7Var2;
                            puVar = puVar2;
                            int i4 = i2;
                            i = i3;
                            try {
                                y97Var.i(i4, a0, a, z7, z3);
                                if (z7) {
                                    awdVar = awdVar3;
                                } else {
                                    awdVar = awdVar2;
                                }
                                if (z3) {
                                    g6eVar2 = g6eVar;
                                } else {
                                    g6eVar2 = g6eVar3;
                                }
                                ta7Var.L0();
                                lx2 lx2Var6 = (lx2) puVar.get(z97Var);
                                if (lx2Var6 != null) {
                                    lx2Var6.h = awdVar;
                                    lx2Var6.i = g6eVar2;
                                }
                            } catch (DeadObjectException unused) {
                                uc7Var.b.k0(z97Var);
                                i3 = i + 1;
                                z5 = z;
                                puVar2 = puVar;
                                K = t06Var;
                                ab7Var2 = ab7Var;
                                z4 = true;
                            } catch (RemoteException e) {
                                e = e;
                                rmf.h("MediaSessionImpl", "Exception in " + z97Var, e);
                                i3 = i + 1;
                                z5 = z;
                                puVar2 = puVar;
                                K = t06Var;
                                ab7Var2 = ab7Var;
                                z4 = true;
                            }
                        } catch (DeadObjectException unused2) {
                            ab7Var = ab7Var2;
                            z = z5;
                            puVar = puVar2;
                            i = i3;
                            z97Var = z97Var2;
                            uc7Var.b.k0(z97Var);
                            i3 = i + 1;
                            z5 = z;
                            puVar2 = puVar;
                            K = t06Var;
                            ab7Var2 = ab7Var;
                            z4 = true;
                        } catch (RemoteException e2) {
                            e = e2;
                            ab7Var = ab7Var2;
                            z = z5;
                            puVar = puVar2;
                            i = i3;
                            z97Var = z97Var2;
                            rmf.h("MediaSessionImpl", "Exception in " + z97Var, e);
                            i3 = i + 1;
                            z5 = z;
                            puVar2 = puVar;
                            K = t06Var;
                            ab7Var2 = ab7Var;
                            z4 = true;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    ab7Var = ab7Var2;
                    z = z5;
                    t06Var = K;
                } catch (RemoteException e3) {
                    e = e3;
                    ab7Var = ab7Var2;
                    z = z5;
                    t06Var = K;
                }
                i3 = i + 1;
                z5 = z;
                puVar2 = puVar;
                K = t06Var;
                ab7Var2 = ab7Var;
                z4 = true;
            }
            boolean z8 = z4;
            this.a = z8;
            this.b = z8;
            return;
        }
        yaf.f(message.what, "Invalid message what=");
    }
}
