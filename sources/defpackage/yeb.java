package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class yeb extends FrameLayout implements rle {
    public nke H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public tm4 M;
    public float N;
    public boolean O;
    public vf1 P;
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public boolean e;
    public vv8 f;
    public TextView h;
    public TextView n;
    public TextView r;
    public TextView s;
    public TextView w;
    public View x;
    public int y;

    @Override
    public final void invalidate() {
        TextView textView = this.s;
        TextView textView2 = this.r;
        TextView textView3 = this.n;
        TextView textView4 = this.h;
        super.invalidate();
        this.f.invalidate();
        int i = this.y;
        int i2 = yle.Ej;
        if (i != yle.v0(null, i2, false)) {
            this.y = yle.v0(null, i2, false);
            textView4.setCompoundDrawablesWithIntrinsicBounds(yle.I(nm.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView4.setCompoundDrawablePadding(nm.M(6.0f));
            textView3.setCompoundDrawablesWithIntrinsicBounds(yle.I(nm.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setCompoundDrawablePadding(nm.M(6.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds(yle.I(nm.M(10.0f), so2.p(this.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView2.setCompoundDrawablePadding(nm.M(6.0f));
            textView.setCompoundDrawablesWithIntrinsicBounds(yle.I(nm.M(10.0f), so2.p(this.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setCompoundDrawablePadding(nm.M(6.0f));
        }
        ane.X(this.H.getTextView(), yle.A6, null);
        ane.h(yle.X6, null, this.x);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tm4 tm4Var = this.M;
        if (tm4Var != null) {
            tm4Var.b = true;
            AnimatorSet animatorSet = (AnimatorSet) tm4Var.e;
            if (!animatorSet.isRunning()) {
                animatorSet.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tm4 tm4Var = this.M;
        if (tm4Var != null) {
            tm4Var.b = false;
            ((AnimatorSet) tm4Var.e).cancel();
        }
    }

    @Override
    public final void updateColors() {
        try {
            if (this.f != null && this.h != null && this.y != yle.v0(null, yle.Ej, false)) {
                invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
