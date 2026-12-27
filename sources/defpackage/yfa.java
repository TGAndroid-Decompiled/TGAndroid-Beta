package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;
public final class yfa extends AnimatorListenerAdapter {
    public final byte a;
    public final ft8 b;

    public yfa(ft8 ft8Var, byte b) {
        this.a = b;
        this.b = ft8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ft8 ft8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) ft8Var.b;
                secretMediaViewer.b0.getNextView().setText((CharSequence) null);
                ct8 ct8Var = secretMediaViewer.c0;
                ct8Var.o0 = false;
                if (ct8Var.p0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) ct8Var.r0.getLayoutParams()).topMargin = ct8Var.p0;
                    ct8Var.p0 = -1;
                    ct8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((SecretMediaViewer) ft8Var.b).b0.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ct8 ct8Var = ((SecretMediaViewer) this.b.b).c0;
                Method method = ct8Var.i0;
                if (method != null) {
                    try {
                        method.invoke(ct8Var, null);
                        return;
                    } catch (Exception e) {
                        mk4.g(e, true);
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
