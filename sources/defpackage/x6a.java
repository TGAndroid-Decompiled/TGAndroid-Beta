package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;
public final class x6a extends AnimatorListenerAdapter {
    public final byte a;
    public final cl8 b;

    public x6a(cl8 cl8Var, byte b) {
        this.a = b;
        this.b = cl8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cl8 cl8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) cl8Var.b;
                secretMediaViewer.Y.getNextView().setText((CharSequence) null);
                zk8 zk8Var = secretMediaViewer.Z;
                zk8Var.l0 = false;
                if (zk8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) zk8Var.o0.getLayoutParams()).topMargin = zk8Var.m0;
                    zk8Var.m0 = -1;
                    zk8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((SecretMediaViewer) cl8Var.b).Y.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                zk8 zk8Var = ((SecretMediaViewer) this.b.b).Z;
                Method method = zk8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(zk8Var, null);
                        return;
                    } catch (Exception e) {
                        bg4.g(e, true);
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
