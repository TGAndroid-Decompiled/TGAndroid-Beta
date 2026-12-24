package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class xb6 extends LinearLayout {
    public final TextView a;
    public final wb6 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final zb6 r;

    public xb6(zb6 zb6Var, Context context) {
        super(context);
        this.r = zb6Var;
        setOrientation(0);
        int i = l8c.c6;
        za6 za6Var = zb6Var.v1;
        setBackground(l8c.d0(l8c.u0(i, za6Var), 2, -1));
        wb6 wb6Var = new wb6(this, context);
        this.b = wb6Var;
        addView(wb6Var, mgf.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = l8c.y8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        n9c.s(imageView2, i2, za6Var, mode);
        wb6Var.addView(this.c, mgf.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        n9c.s(this.d, i2, za6Var, mode);
        this.d.setVisibility(8);
        wb6Var.addView(this.d, mgf.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        n9c.X(textView, i2, za6Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, mgf.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232413);
        imageView4.setScaleType(scaleType);
        n9c.s(imageView4, l8c.b7, za6Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, mgf.o(50, -1));
    }

    public final void a(int i, boolean z, boolean z2) {
        if (z2) {
            ValueAnimator valueAnimator = this.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.h = null;
                a(i, false, false);
                return;
            }
            this.f = z;
            this.d.setImageResource(i);
            this.d.setVisibility(0);
            this.d.setAlpha(1.0f);
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.h = ofFloat;
            ofFloat.addUpdateListener(new v40((byte) 4, this, z));
            this.h.addListener(new so4(this, (byte) 19));
            this.h.setInterpolator(m93.h);
            this.h.setDuration(420L);
            this.h.start();
            return;
        }
        this.c.setImageResource(i);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override
    public final boolean performClick() {
        zb6 zb6Var = this.r;
        o8 o8Var = zb6Var.w1;
        if (o8Var != null && o8Var.isShowing()) {
            zb6Var.w1.d(true);
        }
        return super.performClick();
    }

    public void setIcon(int i) {
        a(i, true, false);
    }

    @Override
    public void setSelected(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.n.setVisibility(i);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }
}
