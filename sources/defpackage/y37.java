package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
public final class y37 extends Handler {
    public boolean a;
    public boolean b;
    public final a47 c;

    public y37(a47 a47Var, Looper looper) {
        super(looper);
        this.c = a47Var;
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
        a47 a47Var;
        boolean z;
        wu5 wu5Var;
        pt ptVar;
        int i;
        x27 x27Var;
        boolean z2;
        ecc eccVar;
        boolean z3;
        int i2;
        qo8 qo8Var;
        a2c a2cVar;
        ecc eccVar2;
        a47 a47Var2 = this.c;
        t57 t57Var = a47Var2.g;
        boolean z4 = true;
        if (message.what == 1) {
            bp8 bp8Var = a47Var2.s;
            a47Var2.t();
            a2c T0 = a47Var2.t.T0();
            a47Var2.t();
            bp8 c = bp8Var.c(T0, a47Var2.t.R0(), a47Var2.s.k);
            a47Var2.s = c;
            boolean z5 = this.a;
            boolean z6 = this.b;
            bp8 b0 = t57Var.b0(c);
            s37 s37Var = t57Var.b;
            bp8 a0 = t57Var.a0(b0);
            ecc eccVar3 = a0.F;
            a2c a2cVar2 = a0.j;
            wu5 L = s37Var.L();
            pt ptVar2 = (pt) s37Var.c;
            int i3 = 0;
            while (i3 < L.size()) {
                x27 x27Var2 = (x27) L.get(i3);
                try {
                    if (!s37Var.X(x27Var2)) {
                        a47Var = a47Var2;
                        z = z5;
                        wu5Var = L;
                        ptVar = ptVar2;
                        i = i3;
                    } else {
                        s37Var.y0();
                        kv2 kv2Var = (kv2) ptVar2.get(x27Var2);
                        kv2Var.getClass();
                        a2c a2cVar3 = kv2Var.h;
                        s37Var.y0();
                        kv2 kv2Var2 = (kv2) ptVar2.get(x27Var2);
                        kv2Var2.getClass();
                        ecc eccVar4 = kv2Var2.i;
                        if (z5 && a2cVar2.equals(a2cVar3)) {
                            z2 = z4;
                        } else {
                            z2 = false;
                        }
                        if (z6 && eccVar3.equals(eccVar4)) {
                            eccVar = eccVar4;
                            z3 = z4;
                        } else {
                            eccVar = eccVar4;
                            z3 = false;
                        }
                        e01 Q = s37Var.Q(x27Var2);
                        if (Q != null) {
                            i2 = Q.d();
                        } else if (!a47Var2.g(x27Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                        s37Var.y0();
                        kv2 kv2Var3 = (kv2) ptVar2.get(x27Var2);
                        s37Var.y0();
                        kv2 kv2Var4 = (kv2) ptVar2.get(x27Var2);
                        s37Var.y0();
                        kv2 kv2Var5 = (kv2) ptVar2.get(x27Var2);
                        if (kv2Var5 != null) {
                            qo8Var = kv2Var5.e;
                        } else {
                            qo8Var = null;
                        }
                        a47Var2.t();
                        qo8 a = m4f.a(qo8Var, a47Var2.t.q());
                        wu5Var = L;
                        try {
                            w27 w27Var = x27Var2.e;
                            w27Var.getClass();
                            z = z5;
                            x27Var = x27Var2;
                            boolean z7 = z2;
                            a47Var = a47Var2;
                            ptVar = ptVar2;
                            int i4 = i2;
                            i = i3;
                            try {
                                w27Var.h(i4, a0, a, z7, z3);
                                if (z7) {
                                    a2cVar = a2cVar3;
                                } else {
                                    a2cVar = a2cVar2;
                                }
                                if (z3) {
                                    eccVar2 = eccVar;
                                } else {
                                    eccVar2 = eccVar3;
                                }
                                s37Var.y0();
                                kv2 kv2Var6 = (kv2) ptVar.get(x27Var);
                                if (kv2Var6 != null) {
                                    kv2Var6.h = a2cVar;
                                    kv2Var6.i = eccVar2;
                                }
                            } catch (DeadObjectException unused) {
                                t57Var.b.g0(x27Var);
                                i3 = i + 1;
                                z5 = z;
                                ptVar2 = ptVar;
                                L = wu5Var;
                                a47Var2 = a47Var;
                                z4 = true;
                            } catch (RemoteException e) {
                                e = e;
                                zpd.g("MediaSessionImpl", "Exception in " + x27Var, e);
                                i3 = i + 1;
                                z5 = z;
                                ptVar2 = ptVar;
                                L = wu5Var;
                                a47Var2 = a47Var;
                                z4 = true;
                            }
                        } catch (DeadObjectException unused2) {
                            a47Var = a47Var2;
                            z = z5;
                            ptVar = ptVar2;
                            i = i3;
                            x27Var = x27Var2;
                            t57Var.b.g0(x27Var);
                            i3 = i + 1;
                            z5 = z;
                            ptVar2 = ptVar;
                            L = wu5Var;
                            a47Var2 = a47Var;
                            z4 = true;
                        } catch (RemoteException e2) {
                            e = e2;
                            a47Var = a47Var2;
                            z = z5;
                            ptVar = ptVar2;
                            i = i3;
                            x27Var = x27Var2;
                            zpd.g("MediaSessionImpl", "Exception in " + x27Var, e);
                            i3 = i + 1;
                            z5 = z;
                            ptVar2 = ptVar;
                            L = wu5Var;
                            a47Var2 = a47Var;
                            z4 = true;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    a47Var = a47Var2;
                    z = z5;
                    wu5Var = L;
                } catch (RemoteException e3) {
                    e = e3;
                    a47Var = a47Var2;
                    z = z5;
                    wu5Var = L;
                }
                i3 = i + 1;
                z5 = z;
                ptVar2 = ptVar;
                L = wu5Var;
                a47Var2 = a47Var;
                z4 = true;
            }
            boolean z8 = z4;
            this.a = z8;
            this.b = z8;
            return;
        }
        oad.d(message.what, "Invalid message what=");
    }
}
