package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;
public final class y7a extends AnimatorListenerAdapter {
    public final byte a;
    public final nm8 b;

    public y7a(nm8 nm8Var, byte b) {
        this.a = b;
        this.b = nm8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nm8 nm8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) nm8Var.b;
                secretMediaViewer.b0.getNextView().setText((CharSequence) null);
                km8 km8Var = secretMediaViewer.c0;
                km8Var.o0 = false;
                if (km8Var.p0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) km8Var.r0.getLayoutParams()).topMargin = km8Var.p0;
                    km8Var.p0 = -1;
                    km8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((SecretMediaViewer) nm8Var.b).b0.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                km8 km8Var = ((SecretMediaViewer) this.b.b).c0;
                Method method = km8Var.i0;
                if (method != null) {
                    try {
                        method.invoke(km8Var, null);
                        return;
                    } catch (Exception e) {
                        ug4.g(e, true);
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
