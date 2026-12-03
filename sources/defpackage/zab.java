package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class zab extends FrameLayout implements ptb {
    public osb E;
    public float F;
    public float G;
    public ValueAnimator H;
    public ValueAnimator I;
    public qk4 J;
    public float K;
    public boolean L;
    public hf1 M;
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public boolean e;
    public yv8 f;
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
        int i2 = wtb.Mj;
        if (i != wtb.w0(null, i2, false)) {
            this.y = wtb.w0(null, i2, false);
            textView4.setCompoundDrawablesWithIntrinsicBounds(wtb.K(pl.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView4.setCompoundDrawablePadding(pl.M(6.0f));
            textView3.setCompoundDrawablesWithIntrinsicBounds(wtb.K(pl.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setCompoundDrawablePadding(pl.M(6.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds(wtb.K(pl.M(10.0f), mo2.o(this.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView2.setCompoundDrawablePadding(pl.M(6.0f));
            textView.setCompoundDrawablesWithIntrinsicBounds(wtb.K(pl.M(10.0f), mo2.o(this.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setCompoundDrawablePadding(pl.M(6.0f));
        }
        uub.X(this.E.getTextView(), wtb.G6, null);
        uub.h(wtb.d7, null, this.x);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qk4 qk4Var = this.J;
        if (qk4Var != null) {
            qk4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) qk4Var.d;
            if (!animatorSet.isRunning()) {
                animatorSet.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        qk4 qk4Var = this.J;
        if (qk4Var != null) {
            qk4Var.a = false;
            ((AnimatorSet) qk4Var.d).cancel();
        }
    }

    @Override
    public final void updateColors() {
        try {
            if (this.f != null && this.h != null && this.y != wtb.w0(null, wtb.Mj, false)) {
                invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
