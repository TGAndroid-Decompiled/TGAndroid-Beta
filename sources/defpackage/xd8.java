package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;
public final class xd8 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final hf8 c;

    public xd8(hf8 hf8Var, boolean z, byte b) {
        this.a = b;
        this.c = hf8Var;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        float hideInterfaceAlpha;
        byte b = this.a;
        boolean z = this.b;
        hf8 hf8Var = this.c;
        switch (b) {
            case 0:
                if (!z) {
                    hf8Var.S2.setVisibility(8);
                    hf8Var.S2.k();
                    return;
                }
                return;
            default:
                ekb ekbVar = hf8Var.d0;
                b6 b6Var = hf8Var.W;
                ImageView imageView = hf8Var.V;
                ImageView imageView2 = hf8Var.U;
                ef8 ef8Var = hf8Var.P0;
                float f2 = 0.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                hf8Var.E3 = f;
                ef8Var.setTranslationY((-bm.M(8.0f)) * hf8Var.E3);
                ef8Var.setAlpha(1.0f - hf8Var.E3);
                imageView2.setTranslationY((-bm.M(8.0f)) * hf8Var.E3);
                imageView2.setAlpha(1.0f - hf8Var.E3);
                imageView.setTranslationY((-bm.M(8.0f)) * hf8Var.E3);
                imageView.setAlpha(1.0f - hf8Var.E3);
                b6Var.setTranslationY((-bm.M(8.0f)) * hf8Var.E3);
                b6Var.setAlpha((1.0f - hf8Var.E3) * hf8Var.F2);
                ie8 ie8Var = hf8Var.x1;
                if (ie8Var != null) {
                    ie8Var.setTranslationY(bm.M(8.0f) * hf8Var.E3);
                    hf8Var.x1.setAlpha(1.0f - hf8Var.E3);
                }
                if (ekbVar != null) {
                    ekbVar.setTranslationY((-bm.M(8.0f)) * hf8Var.E3);
                    ekbVar.setAlpha(1.0f - hf8Var.E3);
                }
                hf8Var.l0.setAlpha(1.0f - hf8Var.E3);
                df8 df8Var = hf8Var.r1;
                if (df8Var != null) {
                    f2 = ((jmb) df8Var).d.W;
                }
                hideInterfaceAlpha = hf8Var.getHideInterfaceAlpha();
                ie8 ie8Var2 = hf8Var.e0;
                if (ie8Var2 != null) {
                    ie8Var2.setAlpha((1.0f - hf8Var.E3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                ImageView imageView3 = hf8Var.o0;
                if (imageView3 != null) {
                    imageView3.setAlpha((1.0f - hf8Var.E3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                ie8 ie8Var3 = hf8Var.q0;
                if (ie8Var3 != null) {
                    ie8Var3.setAlpha((1.0f - hf8Var.E3) * (1.0f - f2) * hideInterfaceAlpha);
                }
                ae8 ae8Var = hf8Var.C1;
                if (ae8Var != null) {
                    ae8Var.setAlpha(1.0f - hf8Var.E3);
                    hf8Var.invalidate();
                }
                hf8Var.D0.invalidate();
                return;
        }
    }
}
