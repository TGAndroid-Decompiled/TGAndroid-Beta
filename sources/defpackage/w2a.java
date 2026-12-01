package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;
public final class w2a extends AnimatorListenerAdapter {
    public final byte a;
    public final yg8 b;

    public w2a(yg8 yg8Var, byte b) {
        this.a = b;
        this.b = yg8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yg8 yg8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) yg8Var.b;
                secretMediaViewer.Y.getNextView().setText((CharSequence) null);
                vg8 vg8Var = secretMediaViewer.Z;
                vg8Var.l0 = false;
                if (vg8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) vg8Var.o0.getLayoutParams()).topMargin = vg8Var.m0;
                    vg8Var.m0 = -1;
                    vg8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((SecretMediaViewer) yg8Var.b).Y.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                vg8 vg8Var = ((SecretMediaViewer) this.b.b).Z;
                Method method = vg8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(vg8Var, null);
                        return;
                    } catch (Exception e) {
                        zd4.g(e, true);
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
