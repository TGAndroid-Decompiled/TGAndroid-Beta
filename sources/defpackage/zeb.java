package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class zeb extends FrameLayout implements oxb {
    public nwb E;
    public float F;
    public float G;
    public ValueAnimator H;
    public ValueAnimator I;
    public tl4 J;
    public float K;
    public boolean L;
    public tf1 M;
    public Paint a;
    public Paint b;
    public Paint c;
    public Paint d;
    public boolean e;
    public lz8 f;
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
        int i2 = vxb.Ej;
        if (i != vxb.v0(null, i2, false)) {
            this.y = vxb.v0(null, i2, false);
            textView4.setCompoundDrawablesWithIntrinsicBounds(vxb.H(bm.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView4.setCompoundDrawablePadding(bm.M(6.0f));
            textView3.setCompoundDrawablesWithIntrinsicBounds(vxb.H(bm.M(10.0f), this.y), (Drawable) null, (Drawable) null, (Drawable) null);
            textView3.setCompoundDrawablePadding(bm.M(6.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds(vxb.H(bm.M(10.0f), hp2.o(this.y, 64)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView2.setCompoundDrawablePadding(bm.M(6.0f));
            textView.setCompoundDrawablesWithIntrinsicBounds(vxb.H(bm.M(10.0f), hp2.o(this.y, 127)), (Drawable) null, (Drawable) null, (Drawable) null);
            textView.setCompoundDrawablePadding(bm.M(6.0f));
        }
        xyb.X(this.E.getTextView(), vxb.A6, null);
        xyb.h(vxb.X6, null, this.x);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tl4 tl4Var = this.J;
        if (tl4Var != null) {
            tl4Var.a = true;
            AnimatorSet animatorSet = (AnimatorSet) tl4Var.d;
            if (!animatorSet.isRunning()) {
                animatorSet.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tl4 tl4Var = this.J;
        if (tl4Var != null) {
            tl4Var.a = false;
            ((AnimatorSet) tl4Var.d).cancel();
        }
    }

    @Override
    public final void updateColors() {
        try {
            if (this.f != null && this.h != null && this.y != vxb.v0(null, vxb.Ej, false)) {
                invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
