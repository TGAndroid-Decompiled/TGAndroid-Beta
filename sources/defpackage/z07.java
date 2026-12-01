package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
public final class z07 extends Handler {
    public boolean a;
    public boolean b;
    public final b17 c;

    public z07(b17 b17Var, Looper looper) {
        super(looper);
        this.c = b17Var;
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
        b17 b17Var;
        boolean z;
        or5 or5Var;
        os osVar;
        int i;
        a07 a07Var;
        boolean z2;
        k7c k7cVar;
        boolean z3;
        int i2;
        pk8 pk8Var;
        exb exbVar;
        k7c k7cVar2;
        b17 b17Var2 = this.c;
        v27 v27Var = b17Var2.g;
        boolean z4 = true;
        if (message.what == 1) {
            al8 al8Var = b17Var2.s;
            b17Var2.t();
            exb T0 = b17Var2.t.T0();
            b17Var2.t();
            al8 c = al8Var.c(T0, b17Var2.t.R0(), b17Var2.s.k);
            b17Var2.s = c;
            boolean z5 = this.a;
            boolean z6 = this.b;
            al8 b0 = v27Var.b0(c);
            u07 u07Var = v27Var.b;
            al8 a0 = v27Var.a0(b0);
            k7c k7cVar3 = a0.F;
            exb exbVar2 = a0.j;
            or5 N = u07Var.N();
            os osVar2 = (os) u07Var.c;
            int i3 = 0;
            while (i3 < N.size()) {
                a07 a07Var2 = (a07) N.get(i3);
                try {
                    if (!u07Var.Y(a07Var2)) {
                        b17Var = b17Var2;
                        z = z5;
                        or5Var = N;
                        osVar = osVar2;
                        i = i3;
                    } else {
                        u07Var.F0();
                        xt2 xt2Var = (xt2) osVar2.get(a07Var2);
                        xt2Var.getClass();
                        exb exbVar3 = xt2Var.h;
                        u07Var.F0();
                        xt2 xt2Var2 = (xt2) osVar2.get(a07Var2);
                        xt2Var2.getClass();
                        k7c k7cVar4 = xt2Var2.i;
                        if (z5 && exbVar2.equals(exbVar3)) {
                            z2 = z4;
                        } else {
                            z2 = false;
                        }
                        if (z6 && k7cVar3.equals(k7cVar4)) {
                            k7cVar = k7cVar4;
                            z3 = z4;
                        } else {
                            k7cVar = k7cVar4;
                            z3 = false;
                        }
                        hz0 S = u07Var.S(a07Var2);
                        if (S != null) {
                            i2 = S.d();
                        } else if (!b17Var2.g(a07Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                        u07Var.F0();
                        xt2 xt2Var3 = (xt2) osVar2.get(a07Var2);
                        u07Var.F0();
                        xt2 xt2Var4 = (xt2) osVar2.get(a07Var2);
                        u07Var.F0();
                        xt2 xt2Var5 = (xt2) osVar2.get(a07Var2);
                        if (xt2Var5 != null) {
                            pk8Var = xt2Var5.e;
                        } else {
                            pk8Var = null;
                        }
                        b17Var2.t();
                        pk8 a = mze.a(pk8Var, b17Var2.t.q());
                        or5Var = N;
                        try {
                            zz6 zz6Var = a07Var2.e;
                            zz6Var.getClass();
                            z = z5;
                            a07Var = a07Var2;
                            boolean z7 = z2;
                            b17Var = b17Var2;
                            osVar = osVar2;
                            int i4 = i2;
                            i = i3;
                            try {
                                zz6Var.h(i4, a0, a, z7, z3);
                                if (z7) {
                                    exbVar = exbVar3;
                                } else {
                                    exbVar = exbVar2;
                                }
                                if (z3) {
                                    k7cVar2 = k7cVar;
                                } else {
                                    k7cVar2 = k7cVar3;
                                }
                                u07Var.F0();
                                xt2 xt2Var6 = (xt2) osVar.get(a07Var);
                                if (xt2Var6 != null) {
                                    xt2Var6.h = exbVar;
                                    xt2Var6.i = k7cVar2;
                                }
                            } catch (DeadObjectException unused) {
                                v27Var.b.j0(a07Var);
                                i3 = i + 1;
                                z5 = z;
                                osVar2 = osVar;
                                N = or5Var;
                                b17Var2 = b17Var;
                                z4 = true;
                            } catch (RemoteException e) {
                                e = e;
                                bld.g("MediaSessionImpl", "Exception in " + a07Var, e);
                                i3 = i + 1;
                                z5 = z;
                                osVar2 = osVar;
                                N = or5Var;
                                b17Var2 = b17Var;
                                z4 = true;
                            }
                        } catch (DeadObjectException unused2) {
                            b17Var = b17Var2;
                            z = z5;
                            osVar = osVar2;
                            i = i3;
                            a07Var = a07Var2;
                            v27Var.b.j0(a07Var);
                            i3 = i + 1;
                            z5 = z;
                            osVar2 = osVar;
                            N = or5Var;
                            b17Var2 = b17Var;
                            z4 = true;
                        } catch (RemoteException e2) {
                            e = e2;
                            b17Var = b17Var2;
                            z = z5;
                            osVar = osVar2;
                            i = i3;
                            a07Var = a07Var2;
                            bld.g("MediaSessionImpl", "Exception in " + a07Var, e);
                            i3 = i + 1;
                            z5 = z;
                            osVar2 = osVar;
                            N = or5Var;
                            b17Var2 = b17Var;
                            z4 = true;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    b17Var = b17Var2;
                    z = z5;
                    or5Var = N;
                } catch (RemoteException e3) {
                    e = e3;
                    b17Var = b17Var2;
                    z = z5;
                    or5Var = N;
                }
                i3 = i + 1;
                z5 = z;
                osVar2 = osVar;
                N = or5Var;
                b17Var2 = b17Var;
                z4 = true;
            }
            boolean z8 = z4;
            this.a = z8;
            this.b = z8;
            return;
        }
        u5d.g(message.what, "Invalid message what=");
    }
}
