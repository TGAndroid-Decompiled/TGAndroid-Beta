package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.PhotoViewer;
public final class yj8 extends AnimatorListenerAdapter {
    public final byte a;
    public final zj8 b;

    public yj8(zj8 zj8Var, byte b) {
        this.a = b;
        this.b = zj8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zj8 zj8Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) zj8Var.b;
                photoViewer.R1.getNextView().setText((CharSequence) null);
                wj8 wj8Var = photoViewer.U1;
                wj8Var.l0 = false;
                if (wj8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) wj8Var.o0.getLayoutParams()).topMargin = wj8Var.m0;
                    wj8Var.m0 = -1;
                    wj8Var.requestLayout();
                    return;
                }
                return;
            default:
                ((PhotoViewer) zj8Var.b).R1.setTranslationY(0.0f);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                wj8 wj8Var = ((PhotoViewer) this.b.b).U1;
                Method method = wj8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(wj8Var, null);
                        return;
                    } catch (Exception e) {
                        lf4.g(e, true);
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
