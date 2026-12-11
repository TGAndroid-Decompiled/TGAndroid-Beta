package defpackage;

import android.app.Activity;
import android.content.Context;
import org.telegram.ui.ActionBar.e;
public final class ya extends whc {
    public final byte o3;
    public final Object p3;

    public ya(Context context, int i, cq8 cq8Var, s19 s19Var, s19 s19Var2, ewb ewbVar, aoa aoaVar) {
        super(context, i, 0, false, cq8Var, s19Var, s19Var2, ewbVar, 3, 1);
        this.o3 = (byte) 3;
        this.p3 = aoaVar;
    }

    @Override
    public final boolean J0(float f) {
        int i;
        switch (this.o3) {
            case 1:
                b32 b32Var = ((l32) this.p3).d;
                int M = am.M(30.0f) + b32Var.f3.b[0];
                if (!b32Var.l1) {
                    i = b32Var.T.c;
                } else {
                    i = 0;
                }
                if (f < M + i) {
                    return false;
                }
                return true;
            default:
                return super.J0(f);
        }
    }

    @Override
    public final void M1() {
        switch (this.o3) {
            case 1:
                l32 l32Var = (l32) this.p3;
                l32Var.d.q1(l32Var, 0);
                return;
            default:
                return;
        }
    }

    @Override
    public final void R1() {
        switch (this.o3) {
            case 2:
                am.e0(((xib) this.p3).b, new vn7(this, (byte) 2));
                return;
            default:
                return;
        }
    }

    @Override
    public final Integer b1(int i) {
        switch (this.o3) {
            case 2:
                return 0;
            case 3:
            default:
                return super.b1(i);
            case 4:
                return 0;
        }
    }

    @Override
    public final void o0(int i) {
        fb fbVar;
        switch (this.o3) {
            case 0:
                if (!canScrollVertically(1) && (fbVar = ((hb) this.p3).E) != null && fbVar.h) {
                    fbVar.d();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.o3;
        Object obj = this.p3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                l32 l32Var = (l32) obj;
                l32Var.d.q1(l32Var, 0);
                return;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((aoa) obj).s();
                return;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((bl9) obj).A0();
                return;
            case 5:
                super.onLayout(z, i, i2, i3, i4);
                ((thc) obj).c = -1;
                return;
        }
    }

    public ya(xib xibVar, Activity activity, int i, uo7 uo7Var, cp6 cp6Var, e83 e83Var) {
        super(activity, i, 0, false, uo7Var, cp6Var, null, e83Var, -1, 0);
        this.o3 = (byte) 2;
        this.p3 = xibVar;
    }

    public ya(hb hbVar, Activity activity, int i, c cVar, wa waVar, gq5 gq5Var) {
        super(activity, i, 0, false, cVar, waVar, null, gq5Var);
        this.o3 = (byte) 0;
        this.p3 = hbVar;
    }

    public ya(l32 l32Var, Context context, int i, c cVar, f32 f32Var, f32 f32Var2, ewb ewbVar) {
        super(context, i, 0, false, cVar, f32Var, f32Var2, ewbVar);
        this.o3 = (byte) 1;
        this.p3 = l32Var;
    }

    public ya(e eVar, e eVar2, qkc qkcVar, vkc vkcVar, wkc wkcVar, byte b) {
        super(eVar2, qkcVar, vkcVar, wkcVar);
        this.o3 = b;
        this.p3 = eVar;
    }
}
