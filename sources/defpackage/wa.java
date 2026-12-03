package defpackage;

import android.app.Activity;
import android.content.Context;
public final class wa extends pfc {
    public final byte n3 = 3;
    public final Object o3;

    public wa(Context context, int i, qn8 qn8Var, ez8 ez8Var, ez8 ez8Var2, rtb rtbVar, qla qlaVar) {
        super(context, i, 0, false, qn8Var, ez8Var, ez8Var2, rtbVar, 3, 1);
        this.o3 = qlaVar;
    }

    @Override
    public final boolean I0(float f) {
        int i;
        switch (this.n3) {
            case 1:
                w22 w22Var = ((g32) this.o3).d;
                int M = ol.M(30.0f) + w22Var.f3.b[0];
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
    public final void M1() {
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
    public final void R1() {
        switch (this.n3) {
            case 2:
                ol.e0(((jgb) this.o3).b, new km7(this, (byte) 2));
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
                ((qla) obj).p();
                return;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((mfc) obj).c = -1;
                return;
        }
    }

    public wa(jgb jgbVar, Activity activity, int i, in7 in7Var, zp6 zp6Var, w73 w73Var) {
        super(activity, i, 0, false, in7Var, zp6Var, null, w73Var, -1, 0);
        this.o3 = jgbVar;
    }

    public wa(fb fbVar, Activity activity, int i, c cVar, ua uaVar, oo5 oo5Var) {
        super(activity, i, 0, false, cVar, uaVar, null, oo5Var);
        this.o3 = fbVar;
    }

    public wa(g32 g32Var, Context context, int i, c cVar, a32 a32Var, a32 a32Var2, rtb rtbVar) {
        super(context, i, 0, false, cVar, a32Var, a32Var2, rtbVar);
        this.o3 = g32Var;
    }

    public wa(mfc mfcVar, mfc mfcVar2, z9b z9bVar, lfc lfcVar, lfc lfcVar2) {
        super(mfcVar2, z9bVar, lfcVar, lfcVar2);
        this.o3 = mfcVar;
    }
}
