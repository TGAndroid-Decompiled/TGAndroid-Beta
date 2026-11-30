package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.Window;
public final class y4b extends AnimatorListenerAdapter {
    public final byte a;
    public final a5b b;

    public y4b(a5b a5bVar, byte b) {
        this.a = b;
        this.b = a5bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a5b a5bVar = this.b;
        switch (b) {
            case 0:
                pf0 pf0Var = a5bVar.b;
                pf0Var.setVisibility(4);
                pf0Var.K = false;
                pf0 pf0Var2 = a5bVar.c;
                pf0Var2.K = true;
                pf0Var.z0 = (byte) 0;
                pf0Var2.z0 = (byte) 0;
                Window window = a5bVar.a;
                if (window != null) {
                    window.clearFlags(16);
                    return;
                }
                return;
            case 1:
                pf0 pf0Var3 = a5bVar.c;
                pf0Var3.setVisibility(4);
                pf0 pf0Var4 = a5bVar.b;
                pf0Var4.z0 = (byte) 0;
                pf0Var3.z0 = (byte) 0;
                pf0Var4.K = true;
                pf0Var3.K = false;
                if (!(pf0Var4 instanceof dua)) {
                    pf0Var4.v0 = true;
                    pf0Var4.x((pf0Var4.H0 * pf0Var4.h0.k) - pf0.l1);
                    pf0Var4.c(true);
                    pf0Var4.invalidate();
                } else {
                    pf0Var4.v0 = false;
                    pf0Var4.d();
                }
                Window window2 = a5bVar.a;
                if (window2 != null) {
                    window2.clearFlags(16);
                    return;
                }
                return;
            default:
                a5bVar.b.z0 = (byte) 0;
                a5bVar.e.setVisibility(8);
                return;
        }
    }
}
