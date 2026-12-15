package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
public final class wyb extends AnimatorListenerAdapter {
    public final byte a;
    public final xyb b;

    public wyb(xyb xybVar, byte b) {
        this.a = b;
        this.b = xybVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xyb xybVar = this.b;
        switch (b) {
            case 0:
                if (xybVar.E == animator) {
                    xybVar.E = null;
                    Bitmap bitmap = xybVar.n;
                    if (bitmap != null) {
                        bitmap.recycle();
                        xybVar.n = null;
                    }
                    if (xybVar.w >= 0) {
                        xybVar.w = -1;
                        xybVar.requestLayout();
                    }
                    xybVar.invalidate();
                    return;
                }
                return;
            default:
                if (xybVar.h == animator) {
                    xybVar.h = null;
                    b1c b1cVar = xybVar.a;
                    if (b1cVar.G != null) {
                        b1cVar.G = null;
                        gf0 gf0Var = b1cVar.b;
                        if (gf0Var != null) {
                            gf0Var.dispose();
                            b1cVar.b = null;
                        }
                        b1cVar.d = null;
                        b1cVar.h = false;
                        b1cVar.invalidate();
                    }
                    if (xybVar.w >= 0) {
                        xybVar.w = -1;
                        xybVar.requestLayout();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
