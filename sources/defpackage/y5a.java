package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class y5a extends AnimatorListenerAdapter {
    public final boolean a;
    public final x5a b;
    public final boolean[] c;
    public final boolean d;
    public final x5a e;
    public final a6a f;

    public y5a(a6a a6aVar, boolean z, x5a x5aVar, boolean[] zArr, boolean z2, x5a x5aVar2) {
        this.f = a6aVar;
        this.a = z;
        this.b = x5aVar;
        this.c = zArr;
        this.d = z2;
        this.e = x5aVar2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        x5a x5aVar;
        a6a a6aVar = this.f;
        f56 f56Var = a6aVar.s;
        boolean z = this.a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        a6aVar.J = f;
        gl.X1(a6aVar.c, a6aVar.d, f, a6aVar.e);
        f56Var.invalidate();
        if (!z) {
            a6aVar.w.setAlpha(a6aVar.J);
        }
        if (a6aVar.J < 0.5f && !z && (x5aVar = this.b) != null) {
            boolean[] zArr = this.c;
            if (!zArr[0]) {
                zArr[0] = true;
                x5aVar.run();
            }
        }
        if (!z) {
            if (this.d) {
                a6aVar.a.b = false;
                a6aVar.Q.i0.invalidate();
            }
            kr7.e().k(kr7.k1, 4);
        }
        a6aVar.L = null;
        f56Var.invalidate();
        x5a x5aVar2 = this.e;
        if (x5aVar2 != null) {
            x5aVar2.run();
        }
    }
}
