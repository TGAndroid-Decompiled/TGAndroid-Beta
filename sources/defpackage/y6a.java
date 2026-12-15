package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;
public final class y6a extends AnimatorListenerAdapter {
    public final byte a;
    public final dl8 b;

    public y6a(dl8 dl8Var, byte b) {
        this.a = b;
        this.b = dl8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dl8 dl8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) dl8Var.b;
                secretMediaViewer.Y.getNextView().setText((CharSequence) null);
                al8 al8Var = secretMediaViewer.Z;
                al8Var.l0 = false;
                if (al8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) al8Var.o0.getLayoutParams()).topMargin = al8Var.m0;
                    al8Var.m0 = -1;
                    al8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((SecretMediaViewer) dl8Var.b).Y.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                al8 al8Var = ((SecretMediaViewer) this.b.b).Z;
                Method method = al8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(al8Var, null);
                        return;
                    } catch (Exception e) {
                        cg4.g(e, true);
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
