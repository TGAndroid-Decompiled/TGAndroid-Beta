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
        bc9 adapter;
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
                pc5 pc5Var = (pc5) obj;
                pc5Var.M = i3;
                pc5Var.N = i2;
                pc5Var.G.setColorFilter(new PorterDuffColorFilter(pc5Var.M, PorterDuff.Mode.MULTIPLY));
                pc5Var.F.setColor(pc5Var.M);
                pc5Var.r.setColor(pc5Var.N);
                pc5Var.K.d(yn2.o(pc5Var.N, 38));
                return;
            case 2:
                ld5 ld5Var = (ld5) obj;
                ld5Var.B0 = i3;
                ld5Var.C0 = i3;
                ld5Var.D0 = i2;
                ld5Var.T.setColor(i2);
                if (ld5Var.S > 0.0f) {
                    ld5Var.invalidate();
                    return;
                }
                return;
            case 3:
                eoa eoaVar = (eoa) obj;
                zma[] zmaVarArr = eoaVar.n0;
                eoaVar.M1.e();
                eoaVar.r1 = false;
                int[] iArr = eoaVar.p1;
                iArr[i3] = i2;
                for (int i4 = 0; i4 < zmaVarArr.length; i4++) {
                    zma zmaVar = zmaVarArr[i4];
                    if (zmaVar != null && zmaVar.h != null && (((i = zmaVar.F) == 0 || eoa.j0(i)) && (adapter = zmaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            eoaVar.w1[0].g(false);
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
                eoaVar.e1();
                return;
            default:
                if (i3 != i2) {
                    ((ugb) obj).Q(i3, i2);
                    return;
                }
                return;
        }
    }
}
