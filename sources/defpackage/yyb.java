package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
public final class yyb extends AnimatorListenerAdapter {
    public final byte a;
    public final zyb b;

    public yyb(zyb zybVar, byte b) {
        this.a = b;
        this.b = zybVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zyb zybVar = this.b;
        switch (b) {
            case 0:
                if (zybVar.E == animator) {
                    zybVar.E = null;
                    Bitmap bitmap = zybVar.n;
                    if (bitmap != null) {
                        bitmap.recycle();
                        zybVar.n = null;
                    }
                    if (zybVar.w >= 0) {
                        zybVar.w = -1;
                        zybVar.requestLayout();
                    }
                    zybVar.invalidate();
                    return;
                }
                return;
            default:
                if (zybVar.h == animator) {
                    zybVar.h = null;
                    d1c d1cVar = zybVar.a;
                    if (d1cVar.G != null) {
                        d1cVar.G = null;
                        gf0 gf0Var = d1cVar.b;
                        if (gf0Var != null) {
                            gf0Var.dispose();
                            d1cVar.b = null;
                        }
                        d1cVar.d = null;
                        d1cVar.h = false;
                        d1cVar.invalidate();
                    }
                    if (zybVar.w >= 0) {
                        zybVar.w = -1;
                        zybVar.requestLayout();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
