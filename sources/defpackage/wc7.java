package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.BitmapDrawable;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class wc7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final KeyEvent.Callback g;

    public wc7(KeyEvent.Callback callback, float f, float f2, float f3, float f4, int i, byte b) {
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
                bd7 bd7Var = (bd7) callback;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bd7Var.y = floatValue;
                float z = nk4.z(1.0f, f4, floatValue, f4);
                ad7 ad7Var = bd7Var.H;
                ad7Var.setScaleX(z);
                ad7Var.setScaleY(z);
                ad7Var.setTranslationX((1.0f - bd7Var.y) * f3);
                ad7Var.setTranslationY((1.0f - bd7Var.y) * f2);
                int i2 = (int) ((1.0f - bd7Var.y) * f);
                bd7Var.h.N(i2, i2);
                float a = dff.a((bd7Var.y * 2.0f) - 1.0f, 0.0f, 1.0f);
                bd7Var.c.setAlpha((int) (a * 255.0f));
                bd7Var.d.setAlpha(a);
                bd7Var.e.setAlpha(a);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = bd7Var.f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((1.0f - bd7Var.y) * i);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(a);
                BitmapDrawable bitmapDrawable = bd7Var.x;
                if (bitmapDrawable != null) {
                    bitmapDrawable.setAlpha((int) (bd7Var.y * 255.0f));
                }
                bd7Var.n.setAlpha(a);
                return;
            default:
                efd efdVar = (efd) callback;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i83 i83Var = i83.h;
                float interpolation = i83Var.getInterpolation(floatValue2);
                float interpolation2 = i83Var.getInterpolation(Math.min(1.0f, (floatValue2 * 320.0f) / 120.0f));
                efdVar.d.setAlpha(((f3 - f4) * interpolation2) + f4);
                efdVar.f.setAlpha(((f - f2) * interpolation2) + f2);
                FrameLayout frameLayout = efdVar.e;
                frameLayout.getLayoutParams().width = Math.round(((efdVar.H - i) * interpolation) + i);
                frameLayout.requestLayout();
                return;
        }
    }
}
