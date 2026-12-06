package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class xcb extends FrameLayout implements kvb {
    public iub E;
    public float F;
    public float G;
    public ValueAnimator H;
    public ValueAnimator I;
    public dl4 J;
    public float K;
    public boolean L;
    public mf1 M;
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public boolean e;
    public ox8 f;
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
        int i2 = svb.Kj;
        if (i != svb.x0(null, i2, false)) {
            this.y = svb.x0(null, i2, false);
            textView4.setCompoundDrawablesWithIntrinsicBounds(svb.K(ul.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView4.setCompoundDrawablePadding(ul.M(6.0f));
            textView3.setCompoundDrawablesWithIntrinsicBounds(svb.K(ul.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setCompoundDrawablePadding(ul.M(6.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds(svb.K(ul.M(10.0f), qo2.o(this.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView2.setCompoundDrawablePadding(ul.M(6.0f));
            textView.setCompoundDrawablesWithIntrinsicBounds(svb.K(ul.M(10.0f), qo2.o(this.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setCompoundDrawablePadding(ul.M(6.0f));
        }
        qwb.X(this.E.getTextView(), svb.G6, null);
        qwb.h(svb.d7, null, this.x);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dl4 dl4Var = this.J;
        if (dl4Var != null) {
            dl4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) dl4Var.d;
            if (!animatorSet.isRunning()) {
                animatorSet.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dl4 dl4Var = this.J;
        if (dl4Var != null) {
            dl4Var.a = false;
            ((AnimatorSet) dl4Var.d).cancel();
        }
    }

    @Override
    public final void updateColors() {
        try {
            if (this.f != null && this.h != null && this.y != svb.x0(null, svb.Kj, false)) {
                invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
