package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class w48 extends LinearLayout {
    public final TextView a;
    public final u48 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final y48 r;

    public w48(y48 y48Var, Context context) {
        super(context);
        this.r = y48Var;
        setOrientation(0);
        int i = nwb.i6;
        hq5 hq5Var = y48Var.g1;
        setBackground(nwb.f0(nwb.w0(i, hq5Var), 2, -1));
        u48 u48Var = new u48(this, context);
        this.b = u48Var;
        addView(u48Var, k1f.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = nwb.E8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        lxb.s(imageView2, i2, hq5Var, mode);
        u48Var.addView(this.c, k1f.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        lxb.s(this.d, i2, hq5Var, mode);
        this.d.setVisibility(8);
        u48Var.addView(this.d, k1f.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        lxb.X(textView, i2, hq5Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, k1f.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232408);
        imageView4.setScaleType(scaleType);
        lxb.s(imageView4, nwb.h7, hq5Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, k1f.o(50, -1));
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
            ofFloat.addUpdateListener(new l30((byte) 7, this, z));
            this.h.addListener(new v48(this, (byte) 0));
            this.h.setInterpolator(t63.h);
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
        y48 y48Var = this.r;
        o8 o8Var = y48Var.h1;
        if (o8Var != null && o8Var.isShowing()) {
            y48Var.h1.d(true);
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
