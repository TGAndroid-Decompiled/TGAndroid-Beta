package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;
public final class y1a extends AnimatorListenerAdapter {
    public final byte a;
    public final sh8 b;

    public y1a(sh8 sh8Var, byte b) {
        this.a = b;
        this.b = sh8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sh8 sh8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) sh8Var.b;
                secretMediaViewer.b0.getNextView().setText((CharSequence) null);
                ph8 ph8Var = secretMediaViewer.c0;
                ph8Var.o0 = false;
                if (ph8Var.p0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) ph8Var.r0.getLayoutParams()).topMargin = ph8Var.p0;
                    ph8Var.p0 = -1;
                    ph8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((SecretMediaViewer) sh8Var.b).b0.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ph8 ph8Var = ((SecretMediaViewer) this.b.b).c0;
                Method method = ph8Var.i0;
                if (method != null) {
                    try {
                        method.invoke(ph8Var, null);
                        return;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
