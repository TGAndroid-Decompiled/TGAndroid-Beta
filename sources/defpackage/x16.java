package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class x16 extends LinearLayout {
    public final TextView a;
    public final w16 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final z16 r;

    public x16(z16 z16Var, Context context) {
        super(context);
        this.r = z16Var;
        setOrientation(0);
        int i = ctb.i6;
        a16 a16Var = z16Var.G1;
        setBackground(ctb.f0(ctb.v0(i, a16Var), 2, -1));
        w16 w16Var = new w16(this, context);
        this.b = w16Var;
        addView(w16Var, uxe.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = ctb.E8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        aub.s(imageView2, i2, a16Var, mode);
        w16Var.addView(this.c, uxe.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        aub.s(this.d, i2, a16Var, mode);
        this.d.setVisibility(8);
        w16Var.addView(this.d, uxe.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        aub.X(textView, i2, a16Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, uxe.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232406);
        imageView4.setScaleType(scaleType);
        aub.s(imageView4, ctb.h7, a16Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, uxe.o(50, -1));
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
            ofFloat.addUpdateListener(new n20((byte) 4, this, z));
            this.h.addListener(new gd5(this, (byte) 10));
            this.h.setInterpolator(q53.h);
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
        z16 z16Var = this.r;
        m8 m8Var = z16Var.H1;
        if (m8Var != null && m8Var.isShowing()) {
            z16Var.H1.d(true);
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
