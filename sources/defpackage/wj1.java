package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
public final class wj1 extends lqb implements lx4 {
    public final byte a;
    public boolean b;
    public Object c;
    public final Object d;
    public final Object e;

    public wj1(Object obj, Object obj2, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.d = obj;
        this.e = obj2;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                wj1 wj1Var = new wj1((gr4) obj3, (yj1) obj2, wy2Var, (byte) 0);
                wj1Var.c = obj;
                return wj1Var;
            default:
                wj1 wj1Var2 = new wj1((pa3) obj3, (lx4) obj2, wy2Var, (byte) 1);
                wj1Var2.c = obj;
                return wj1Var2;
        }
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        a8f a8fVar = a8f.a;
        rz2 rz2Var = (rz2) obj;
        wy2 wy2Var = (wy2) obj2;
        switch (b) {
            case 0:
                return ((wj1) create(rz2Var, wy2Var)).invokeSuspend(a8fVar);
            default:
                return ((wj1) create(rz2Var, wy2Var)).invokeSuspend(a8fVar);
        }
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b = this.a;
        Object obj2 = this.e;
        sz2 sz2Var = sz2.a;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                boolean z = this.b;
                a8f a8fVar = a8f.a;
                if (z) {
                    if (z) {
                        wzh.b(obj);
                    } else {
                        rfe.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    wzh.b(obj);
                    rz2 rz2Var = (rz2) this.c;
                    gr4 gr4Var = (gr4) obj3;
                    yj1 yj1Var = (yj1) obj2;
                    jz2 jz2Var = yj1Var.a;
                    int i = yj1Var.b;
                    if (i == -3) {
                        i = -2;
                    }
                    r21 r21Var = yj1Var.c;
                    lx4 xj1Var = new xj1(yj1Var, null, (byte) 0);
                    vy8 vy8Var = new vy8(qhh.b(rz2Var, jz2Var), yyg.a(i, r21Var, 4));
                    vy8Var.R(uz2.b, vy8Var, xj1Var);
                    this.b = true;
                    Object a = xoh.a(gr4Var, vy8Var, true, this);
                    if (a != sz2Var) {
                        a = a8fVar;
                    }
                    if (a == sz2Var) {
                        return sz2Var;
                    }
                }
                return a8fVar;
            default:
                pa3 pa3Var = (pa3) obj3;
                boolean z2 = this.b;
                if (z2) {
                    if (z2) {
                        wzh.b(obj);
                        return obj;
                    }
                    rfe.b("call to 'resume' before 'invoke' with coroutine");
                } else {
                    wzh.b(obj);
                    sr2 a2 = agh.a();
                    ua7 ua7Var = new ua7((lx4) obj2, a2, pa3Var.h.j(), ((rz2) this.c).c());
                    zia ziaVar = pa3Var.l;
                    Object d = ((t21) ziaVar.d).d(ua7Var);
                    if (d instanceof dl1) {
                        Throwable th = ((dl1) d).a;
                        if (th == null) {
                            throw new IllegalStateException("Channel was closed normally");
                        }
                        throw th;
                    } else if (!(d instanceof el1)) {
                        if (((AtomicInteger) ((sw9) ziaVar.e).b).getAndIncrement() == 0) {
                            uwg.b((rz2) ziaVar.b, new ao4(ziaVar, null));
                        }
                        this.b = true;
                        Object h = a2.h(this);
                        if (h == sz2Var) {
                            return sz2Var;
                        }
                        return h;
                    } else {
                        rfe.b("Check failed.");
                    }
                }
                return null;
        }
    }
}
