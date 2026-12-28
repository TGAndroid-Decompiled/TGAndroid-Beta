package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class wbb extends FrameLayout {
    public static int K;
    public float H;
    public boolean I;
    public float J;
    public final byte a;
    public float b;
    public boolean c;
    public boolean d;
    public final cg0 e;
    public final ImageView f;
    public final l77 h;
    public final View n;
    public boolean r;
    public final int s;
    public lob w;
    public boolean x;
    public ValueAnimator y;

    public wbb(Context context, int i) {
        super(context);
        this.a = i;
        int i2 = K;
        K = i2 + 1;
        this.s = i2;
        if (i == 2) {
            cg0 cg0Var = new cg0(getContext());
            this.e = cg0Var;
            cg0Var.setLayerNum(1);
            cg0Var.setAspectFit(false);
            cg0Var.setRoundRadius(nm.M(6.0f));
            addView(cg0Var, nqh.e(26, 26, 17));
            this.n = cg0Var;
        } else if (i == 1) {
            ImageView imageView = new ImageView(context);
            this.f = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            addView(imageView, nqh.e(24, 24, 17));
            this.n = imageView;
        } else {
            cg0 cg0Var2 = new cg0(getContext());
            this.e = cg0Var2;
            cg0Var2.setLayerNum(1);
            cg0Var2.setAspectFit(true);
            cg0Var2.setRoundRadius(nm.M(6.0f));
            addView(cg0Var2, nqh.e(26, 26, 17));
            this.n = cg0Var2;
        }
        l77 l77Var = new l77(context, (byte) 10);
        this.h = l77Var;
        l77Var.addOnLayoutChangeListener(new em1(this, (byte) 12));
        l77Var.setLines(1);
        l77Var.setEllipsize(TextUtils.TruncateAt.END);
        l77Var.setTextSize(1, 11.0f);
        l77Var.setGravity(1);
        cke.X(l77Var, aje.A6, null);
        addView(l77Var, nqh.d(-1, -2.0f, 81, 8.0f, 0.0f, 8.0f, 10.0f));
        l77Var.setVisibility(8);
    }

    public final void a(float f) {
        float f2;
        float f3;
        byte b = this.a;
        if (b == 2) {
            return;
        }
        boolean z = this.r;
        View view = this.n;
        if (z) {
            if (b == 1) {
                f2 = 24.0f;
                f3 = 38.0f;
            } else {
                f2 = 26.0f;
                f3 = 44.0f;
            }
            int i = b3a.x0;
            float f4 = 1.0f - f;
            view.setTranslationY((((nm.M(36.0f - f2) / 2.0f) - (nm.M(86.0f - f3) / 2.0f)) * f4) - (nm.M(8.0f) * f));
            view.setTranslationX(((nm.M(33.0f - f2) / 2.0f) - (nm.M(64.0f - f3) / 2.0f)) * f4);
            float max = Math.max(0.0f, (f - 0.5f) / 0.5f);
            l77 l77Var = this.h;
            l77Var.setAlpha(max);
            l77Var.setTranslationY((-nm.M(40.0f)) * f4);
            l77Var.setTranslationX((-nm.M(12.0f)) * f4);
            view.setPivotX(0.0f);
            view.setPivotY(0.0f);
            float f5 = ((f2 / f3) * f4) + f;
            view.setScaleX(f5);
            view.setScaleY(f5);
            return;
        }
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
    }

    public float getTextWidth() {
        return this.J;
    }

    public void setExpanded(boolean z) {
        float f;
        float f2;
        float f3;
        int i;
        byte b = this.a;
        if (b != 2) {
            this.r = z;
            if (b == 1) {
                f = 24.0f;
                f2 = 38.0f;
            } else {
                f = 26.0f;
                f2 = 44.0f;
            }
            View view = this.n;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (z) {
                f3 = f2;
            } else {
                f3 = f;
            }
            layoutParams.width = nm.M(f3);
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (z) {
                f = f2;
            }
            layoutParams2.height = nm.M(f);
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            this.h.setVisibility(i);
            if (b != 1 && this.x) {
                this.e.setRoundRadius(nm.M(view.getLayoutParams().width / 2.0f));
            }
        }
    }
}
