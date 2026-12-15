package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
public final class zn6 extends AnimatorListenerAdapter {
    public final byte a;
    public final ao6 b;

    public zn6(ao6 ao6Var, byte b) {
        this.a = b;
        this.b = ao6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ao6 ao6Var = this.b;
        switch (b) {
            case 0:
                if (bm.D1()) {
                    ao6Var.h.requestFocus();
                    return;
                }
                return;
            default:
                if (ao6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ao6Var.getParent()).removeView(ao6Var);
                }
                ao6Var.c.setVisibility(0);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ao6 ao6Var = this.b;
                ao6Var.c.setVisibility(8);
                int measuredWidth = (int) (ao6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (ao6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(eyb.v0(null, eyb.X5, false));
                ao6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / 150));
                ao6Var.d.setBackground(new BitmapDrawable(ao6Var.getContext().getResources(), createBitmap));
                ao6Var.d.setAlpha(0.0f);
                ao6Var.d.setVisibility(0);
                ao6Var.b.addView(ao6Var);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
