package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
public final class wn6 extends AnimatorListenerAdapter {
    public final byte a;
    public final xn6 b;

    public wn6(xn6 xn6Var, byte b) {
        this.a = b;
        this.b = xn6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xn6 xn6Var = this.b;
        switch (b) {
            case 0:
                if (bm.D1()) {
                    xn6Var.h.requestFocus();
                    return;
                }
                return;
            default:
                if (xn6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) xn6Var.getParent()).removeView(xn6Var);
                }
                xn6Var.c.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                xn6 xn6Var = this.b;
                xn6Var.c.setVisibility(8);
                int measuredWidth = (int) (xn6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (xn6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(vxb.v0(null, vxb.X5, false));
                xn6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / 150));
                xn6Var.d.setBackground(new BitmapDrawable(xn6Var.getContext().getResources(), createBitmap));
                xn6Var.d.setAlpha(0.0f);
                xn6Var.d.setVisibility(0);
                xn6Var.b.addView(xn6Var);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
