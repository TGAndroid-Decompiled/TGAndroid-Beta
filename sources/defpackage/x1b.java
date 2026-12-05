package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;
public final class x1b extends AnimatorListenerAdapter {
    public final byte a;
    public final z1b b;

    public x1b(z1b z1bVar, byte b) {
        this.a = b;
        this.b = z1bVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z1b z1bVar = this.b;
        switch (b) {
            case 0:
                z1bVar.k0 = false;
                return;
            case 1:
                z1bVar.k0 = false;
                return;
            case 2:
                z1bVar.P.setVisibility(4);
                return;
            case 3:
                z1bVar.z0 = z1bVar.y0;
                z1bVar.d(z1bVar.b0);
                return;
            default:
                z1bVar.A0 = 1.0f;
                FrameLayout frameLayout = z1bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(z1bVar.A0);
                z1bVar.invalidate();
                return;
        }
    }
}
