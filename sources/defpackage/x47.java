package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.BitmapDrawable;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class x47 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final KeyEvent.Callback g;

    public x47(KeyEvent.Callback callback, float f, float f2, float f3, float f4, int i, byte b) {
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
                c57 c57Var = (c57) callback;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c57Var.y = floatValue;
                float z = en4.z(1.0f, f4, floatValue, f4);
                b57 b57Var = c57Var.E;
                b57Var.setScaleX(z);
                b57Var.setScaleY(z);
                b57Var.setTranslationX((1.0f - c57Var.y) * f3);
                b57Var.setTranslationY((1.0f - c57Var.y) * f2);
                int i2 = (int) ((1.0f - c57Var.y) * f);
                c57Var.h.N(i2, i2);
                float a = yze.a((c57Var.y * 2.0f) - 1.0f, 0.0f, 1.0f);
                c57Var.c.setAlpha((int) (a * 255.0f));
                c57Var.d.setAlpha(a);
                c57Var.e.setAlpha(a);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = c57Var.f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((1.0f - c57Var.y) * i);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(a);
                BitmapDrawable bitmapDrawable = c57Var.x;
                if (bitmapDrawable != null) {
                    bitmapDrawable.setAlpha((int) (c57Var.y * 255.0f));
                }
                c57Var.n.setAlpha(a);
                return;
            default:
                j0d j0dVar = (j0d) callback;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k63 k63Var = k63.h;
                float interpolation = k63Var.getInterpolation(floatValue2);
                float interpolation2 = k63Var.getInterpolation(Math.min(1.0f, (floatValue2 * 320.0f) / 120.0f));
                j0dVar.d.setAlpha(((f3 - f4) * interpolation2) + f4);
                j0dVar.f.setAlpha(((f - f2) * interpolation2) + f2);
                FrameLayout frameLayout = j0dVar.e;
                frameLayout.getLayoutParams().width = Math.round(((j0dVar.E - i) * interpolation) + i);
                frameLayout.requestLayout();
                return;
        }
    }
}
