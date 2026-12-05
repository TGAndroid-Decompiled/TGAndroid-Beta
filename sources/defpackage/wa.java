package defpackage;

import android.app.Activity;
import android.content.Context;
public final class wa extends fhc {
    public final byte n3 = 3;
    public final Object o3;

    public wa(Context context, int i, zo8 zo8Var, l09 l09Var, l09 l09Var2, hvb hvbVar, ana anaVar) {
        super(context, i, 0, false, zo8Var, l09Var, l09Var2, hvbVar, 3, 1);
        this.o3 = anaVar;
    }

    @Override
    public final boolean I0(float f) {
        int i;
        switch (this.n3) {
            case 1:
                w22 w22Var = ((g32) this.o3).d;
                int M = pl.M(30.0f) + w22Var.f3.b[0];
                if (!w22Var.l1) {
                    i = w22Var.T.c;
                } else {
                    i = 0;
                }
                if (f < M + i) {
                    return false;
                }
                return true;
            default:
                return super.I0(f);
        }
    }

    @Override
    public final void L1() {
        switch (this.n3) {
            case 1:
                g32 g32Var = (g32) this.o3;
                g32Var.d.q1(g32Var, 0);
                return;
            default:
                return;
        }
    }

    @Override
    public final void Q1() {
        switch (this.n3) {
            case 2:
                pl.e0(((xhb) this.o3).b, new wm7(this, (byte) 2));
                return;
            default:
                return;
        }
    }

    @Override
    public final Integer a1(int i) {
        switch (this.n3) {
            case 2:
                return 0;
            default:
                return super.a1(i);
        }
    }

    @Override
    public final void o0(int i) {
        db dbVar;
        switch (this.n3) {
            case 0:
                if (!canScrollVertically(1) && (dbVar = ((fb) this.o3).E) != null && dbVar.h) {
                    dbVar.d();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.n3;
        Object obj = this.o3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                g32 g32Var = (g32) obj;
                g32Var.d.q1(g32Var, 0);
                return;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((ana) obj).r();
                return;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((chc) obj).c = -1;
                return;
        }
    }

    public wa(xhb xhbVar, Activity activity, int i, un7 un7Var, mq6 mq6Var, w73 w73Var) {
        super(activity, i, 0, false, un7Var, mq6Var, null, w73Var, -1, 0);
        this.o3 = xhbVar;
    }

    public wa(fb fbVar, Activity activity, int i, c cVar, ua uaVar, xo5 xo5Var) {
        super(activity, i, 0, false, cVar, uaVar, null, xo5Var);
        this.o3 = fbVar;
    }

    public wa(g32 g32Var, Context context, int i, c cVar, a32 a32Var, a32 a32Var2, hvb hvbVar) {
        super(context, i, 0, false, cVar, a32Var, a32Var2, hvbVar);
        this.o3 = g32Var;
    }

    public wa(chc chcVar, chc chcVar2, o6b o6bVar, bhc bhcVar, bhc bhcVar2) {
        super(chcVar2, o6bVar, bhcVar, bhcVar2);
        this.o3 = chcVar;
    }
}
