package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.Window;
public final class x6b extends AnimatorListenerAdapter {
    public final byte a;
    public final z6b b;

    public x6b(z6b z6bVar, byte b) {
        this.a = b;
        this.b = z6bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z6b z6bVar = this.b;
        switch (b) {
            case 0:
                mg0 mg0Var = z6bVar.b;
                mg0Var.setVisibility(4);
                mg0Var.K = false;
                mg0 mg0Var2 = z6bVar.c;
                mg0Var2.K = true;
                mg0Var.z0 = (byte) 0;
                mg0Var2.z0 = (byte) 0;
                Window window = z6bVar.a;
                if (window != null) {
                    window.clearFlags(16);
                    return;
                }
                return;
            case 1:
                mg0 mg0Var3 = z6bVar.c;
                mg0Var3.setVisibility(4);
                mg0 mg0Var4 = z6bVar.b;
                mg0Var4.z0 = (byte) 0;
                mg0Var3.z0 = (byte) 0;
                mg0Var4.K = true;
                mg0Var3.K = false;
                if (!(mg0Var4 instanceof bwa)) {
                    mg0Var4.v0 = true;
                    mg0Var4.x((mg0Var4.H0 * mg0Var4.h0.k) - mg0.l1);
                    mg0Var4.c(true);
                    mg0Var4.invalidate();
                } else {
                    mg0Var4.v0 = false;
                    mg0Var4.d();
                }
                Window window2 = z6bVar.a;
                if (window2 != null) {
                    window2.clearFlags(16);
                    return;
                }
                return;
            default:
                z6bVar.b.z0 = (byte) 0;
                z6bVar.e.setVisibility(8);
                return;
        }
    }
}
