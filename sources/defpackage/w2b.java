package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class w2b extends AnimatorListenerAdapter {
    public final byte a;
    public final y2b b;

    public w2b(y2b y2bVar, byte b) {
        this.a = b;
        this.b = y2bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y2b y2bVar = this.b;
        switch (b) {
            case 0:
                y2bVar.o0 = false;
                return;
            case 1:
                y2bVar.o0 = false;
                return;
            case 2:
                y2bVar.T.setVisibility(4);
                return;
            case 3:
                y2bVar.D0 = y2bVar.C0;
                y2bVar.d(y2bVar.f0);
                return;
            default:
                y2bVar.E0 = 1.0f;
                FrameLayout frameLayout = y2bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(y2bVar.E0);
                y2bVar.invalidate();
                return;
        }
    }
}
