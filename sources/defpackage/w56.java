package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class w56 extends LinearLayout {
    public final TextView a;
    public final v56 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final y56 r;

    public w56(y56 y56Var, Context context) {
        super(context);
        this.r = y56Var;
        setOrientation(0);
        int i = p0c.c6;
        y46 y46Var = y56Var.s1;
        setBackground(p0c.d0(p0c.u0(i, y46Var), 2, -1));
        v56 v56Var = new v56(this, context);
        this.b = v56Var;
        addView(v56Var, o6f.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = p0c.y8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        r1c.s(imageView2, i2, y46Var, mode);
        v56Var.addView(this.c, o6f.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        r1c.s(this.d, i2, y46Var, mode);
        this.d.setVisibility(8);
        v56Var.addView(this.d, o6f.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        r1c.X(textView, i2, y46Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, o6f.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232412);
        imageView4.setScaleType(scaleType);
        r1c.s(imageView4, p0c.b7, y46Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, o6f.o(50, -1));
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
            ofFloat.addUpdateListener(new k30((byte) 4, this, z));
            this.h.addListener(new xx4(this, (byte) 17));
            this.h.setInterpolator(a73.h);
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
        y56 y56Var = this.r;
        o8 o8Var = y56Var.t1;
        if (o8Var != null && o8Var.isShowing()) {
            y56Var.t1.d(true);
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
