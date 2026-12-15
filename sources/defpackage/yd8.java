package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yd8 extends AnimatorListenerAdapter {
    public final byte a;
    public final hf8 b;

    public yd8(hf8 hf8Var, byte b) {
        this.a = b;
        this.b = hf8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ce8 ce8Var;
        Runnable runnable;
        byte b = this.a;
        hf8 hf8Var = this.b;
        switch (b) {
            case 0:
                hf8Var.U2 = 0.0f;
                hf8Var.S2.setAlpha(1.0f);
                hf8Var.S2.setVisibility(8);
                hf8Var.S2.k();
                return;
            default:
                super.onAnimationEnd(animator);
                hf8Var.o2.e();
                hf8Var.i2 = hf8Var.P1;
                ae8 ae8Var = hf8Var.C1;
                if (ae8Var != null && (runnable = ae8Var.x) != null) {
                    runnable.run();
                    ae8Var.x = null;
                }
                if (hf8Var.l1 && !hf8Var.W1) {
                    smb smbVar = ((jmb) hf8Var.r1).d;
                    if (smbVar.y) {
                        smbVar.y = false;
                        smbVar.U();
                    }
                }
                if (!hf8Var.W1 && (ce8Var = hf8Var.E2) != null) {
                    ce8Var.setVisibility(8);
                }
                hf8Var.w2 = true;
                hf8Var.invalidate();
                return;
        }
    }
}
