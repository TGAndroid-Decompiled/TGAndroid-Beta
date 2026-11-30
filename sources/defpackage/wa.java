package defpackage;

import android.app.Activity;
import android.content.Context;
public final class wa extends odc {
    public final byte n3 = 3;
    public final Object o3;

    public wa(Context context, int i, wl8 wl8Var, kx8 kx8Var, kx8 kx8Var2, trb trbVar, wja wjaVar) {
        super(context, i, 0, false, wl8Var, kx8Var, kx8Var2, trbVar, 3, 1);
        this.o3 = wjaVar;
    }

    @Override
    public final boolean H0(float f) {
        int i;
        switch (this.n3) {
            case 1:
                s12 s12Var = ((c22) this.o3).b;
                int M = hl.M(30.0f) + s12Var.Y3[0];
                if (!s12Var.a2) {
                    i = hl.m;
                } else {
                    i = 0;
                }
                if (f < M + i) {
                    return false;
                }
                return true;
            default:
                return super.H0(f);
        }
    }

    @Override
    public final void I1() {
        switch (this.n3) {
            case 1:
                c22 c22Var = (c22) this.o3;
                c22Var.b.I1(c22Var, 0);
                return;
            default:
                return;
        }
    }

    @Override
    public final void N1() {
        switch (this.n3) {
            case 2:
                hl.e0(((meb) this.o3).b, new uk7(this, (byte) 2));
                return;
            default:
                return;
        }
    }

    @Override
    public final Integer Z0(int i) {
        switch (this.n3) {
            case 2:
                return 0;
            default:
                return super.Z0(i);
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
                c22 c22Var = (c22) obj;
                c22Var.b.I1(c22Var, 0);
                return;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((wja) obj).p();
                return;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((ldc) obj).c = -1;
                return;
        }
    }

    public wa(meb mebVar, Activity activity, int i, tl7 tl7Var, fp6 fp6Var, j63 j63Var) {
        super(activity, i, 0, false, tl7Var, fp6Var, null, j63Var, -1, 0);
        this.o3 = mebVar;
    }

    public wa(fb fbVar, Activity activity, int i, c cVar, ua uaVar, xm5 xm5Var) {
        super(activity, i, 0, false, cVar, uaVar, null, xm5Var);
        this.o3 = fbVar;
    }

    public wa(c22 c22Var, Context context, int i, c cVar, w12 w12Var, w12 w12Var2, trb trbVar) {
        super(context, i, 0, false, cVar, w12Var, w12Var2, trbVar);
        this.o3 = c22Var;
    }

    public wa(ldc ldcVar, ldc ldcVar2, b8b b8bVar, kdc kdcVar, kdc kdcVar2) {
        super(ldcVar2, b8bVar, kdcVar, kdcVar2);
        this.o3 = ldcVar;
    }
}
