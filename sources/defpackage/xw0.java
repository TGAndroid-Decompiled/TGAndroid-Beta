package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
public final class xw0 extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public xw0(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        int i;
        cc9 adapter;
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        int i3 = this.b;
        switch (b) {
            case 0:
                ix0 ix0Var = (ix0) obj;
                ix0Var.T = yn2.f(1.0f, i3, i2);
                ix0Var.i();
                return;
            case 1:
                oc5 oc5Var = (oc5) obj;
                oc5Var.M = i3;
                oc5Var.N = i2;
                oc5Var.G.setColorFilter(new PorterDuffColorFilter(oc5Var.M, PorterDuff.Mode.MULTIPLY));
                oc5Var.F.setColor(oc5Var.M);
                oc5Var.r.setColor(oc5Var.N);
                oc5Var.K.d(yn2.o(oc5Var.N, 38));
                return;
            case 2:
                kd5 kd5Var = (kd5) obj;
                kd5Var.B0 = i3;
                kd5Var.C0 = i3;
                kd5Var.D0 = i2;
                kd5Var.T.setColor(i2);
                if (kd5Var.S > 0.0f) {
                    kd5Var.invalidate();
                    return;
                }
                return;
            case 3:
                foa foaVar = (foa) obj;
                zma[] zmaVarArr = foaVar.n0;
                foaVar.M1.e();
                foaVar.r1 = false;
                int[] iArr = foaVar.p1;
                iArr[i3] = i2;
                for (int i4 = 0; i4 < zmaVarArr.length; i4++) {
                    zma zmaVar = zmaVarArr[i4];
                    if (zmaVar != null && zmaVar.h != null && (((i = zmaVar.F) == 0 || foa.j0(i)) && (adapter = zmaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            foaVar.w1[0].g(false);
                        }
                        zmaVarArr[i4].x.x1(iArr[i3]);
                        zmaVarArr[i4].h.c0();
                        if (adapter.b() == b2) {
                            gl.W3(zmaVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                        zmaVarArr[i4].n.setVisibility(8);
                    }
                }
                foaVar.e1();
                return;
            default:
                if (i3 != i2) {
                    ((vgb) obj).Q(i3, i2);
                    return;
                }
                return;
        }
    }
}
