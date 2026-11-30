package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class yy7 extends LinearLayout {
    public final TextView a;
    public final xy7 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final az7 r;

    public yy7(az7 az7Var, Context context) {
        super(context);
        this.r = az7Var;
        setOrientation(0);
        int i = pqb.i6;
        tl5 tl5Var = az7Var.q1;
        setBackground(pqb.f0(pqb.v0(i, tl5Var), 2, -1));
        xy7 xy7Var = new xy7(this, context);
        this.b = xy7Var;
        addView(xy7Var, que.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = pqb.E8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        nrb.s(imageView2, i2, tl5Var, mode);
        xy7Var.addView(this.c, que.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        nrb.s(this.d, i2, tl5Var, mode);
        this.d.setVisibility(8);
        xy7Var.addView(this.d, que.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        nrb.X(textView, i2, tl5Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, que.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232406);
        imageView4.setScaleType(scaleType);
        nrb.s(imageView4, pqb.h7, tl5Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, que.o(50, -1));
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
            ofFloat.addUpdateListener(new d20((byte) 7, this, z));
            this.h.addListener(new yd5(this, (byte) 22));
            this.h.setInterpolator(t43.h);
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
        az7 az7Var = this.r;
        m8 m8Var = az7Var.r1;
        if (m8Var != null && m8Var.isShowing()) {
            az7Var.r1.d(true);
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
