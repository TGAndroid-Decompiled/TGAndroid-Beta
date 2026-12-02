package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.BitmapDrawable;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class w47 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final KeyEvent.Callback g;

    public w47(KeyEvent.Callback callback, float f, float f2, float f3, float f4, int i, byte b) {
        this.a = b;
        this.g = callback;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = this.f;
        float f = this.e;
        float f2 = this.d;
        float f3 = this.c;
        float f4 = this.b;
        KeyEvent.Callback callback = this.g;
        switch (b) {
            case 0:
                b57 b57Var = (b57) callback;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b57Var.y = floatValue;
                float A = jg4.A(1.0f, f4, floatValue, f4);
                a57 a57Var = b57Var.E;
                a57Var.setScaleX(A);
                a57Var.setScaleY(A);
                a57Var.setTranslationX((1.0f - b57Var.y) * f3);
                a57Var.setTranslationY((1.0f - b57Var.y) * f2);
                int i2 = (int) ((1.0f - b57Var.y) * f);
                b57Var.h.N(i2, i2);
                float a = zze.a((b57Var.y * 2.0f) - 1.0f, 0.0f, 1.0f);
                b57Var.c.setAlpha((int) (a * 255.0f));
                b57Var.d.setAlpha(a);
                b57Var.e.setAlpha(a);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = b57Var.f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((1.0f - b57Var.y) * i);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(a);
                BitmapDrawable bitmapDrawable = b57Var.x;
                if (bitmapDrawable != null) {
                    bitmapDrawable.setAlpha((int) (b57Var.y * 255.0f));
                }
                b57Var.n.setAlpha(a);
                return;
            default:
                j0d j0dVar = (j0d) callback;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j63 j63Var = j63.h;
                float interpolation = j63Var.getInterpolation(floatValue2);
                float interpolation2 = j63Var.getInterpolation(Math.min(1.0f, (floatValue2 * 320.0f) / 120.0f));
                j0dVar.d.setAlpha(((f3 - f4) * interpolation2) + f4);
                j0dVar.f.setAlpha(((f - f2) * interpolation2) + f2);
                FrameLayout frameLayout = j0dVar.e;
                frameLayout.getLayoutParams().width = Math.round(((j0dVar.E - i) * interpolation) + i);
                frameLayout.requestLayout();
                return;
        }
    }
}
