package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class w2b extends AnimatorListenerAdapter {
    public final byte a;
    public final z2b b;

    public w2b(z2b z2bVar, byte b) {
        this.a = b;
        this.b = z2bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z2b z2bVar = this.b;
        switch (b) {
            case 0:
                z2bVar.l0 = false;
                return;
            case 1:
                z2bVar.l0 = false;
                return;
            case 2:
                z2bVar.Q.setVisibility(4);
                return;
            case 3:
                z2bVar.A0 = z2bVar.z0;
                z2bVar.d(z2bVar.c0);
                return;
            default:
                z2bVar.B0 = 1.0f;
                FrameLayout frameLayout = z2bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(z2bVar.B0);
                z2bVar.invalidate();
                return;
        }
    }
}
