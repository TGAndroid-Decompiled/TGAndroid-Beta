package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class w16 extends LinearLayout {
    public final TextView a;
    public final v16 b;
    public ImageView c;
    public ImageView d;
    public float e;
    public boolean f;
    public ValueAnimator h;
    public final ImageView n;
    public final y16 r;

    public w16(y16 y16Var, Context context) {
        super(context);
        this.r = y16Var;
        setOrientation(0);
        int i = zsb.i6;
        z06 z06Var = y16Var.G1;
        setBackground(zsb.f0(zsb.v0(i, z06Var), 2, -1));
        v16 v16Var = new v16(this, context);
        this.b = v16Var;
        addView(v16Var, rxe.t(-2, -2, 19, 16, 0, 16, 0));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = this.c;
        int i2 = zsb.E8;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_ATOP;
        xtb.s(imageView2, i2, z06Var, mode);
        v16Var.addView(this.c, rxe.e(-2, -2, 17));
        ImageView imageView3 = new ImageView(context);
        this.d = imageView3;
        imageView3.setScaleType(scaleType);
        xtb.s(this.d, i2, z06Var, mode);
        this.d.setVisibility(8);
        v16Var.addView(this.d, rxe.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.a = textView;
        xtb.X(textView, i2, z06Var);
        textView.setTextSize(1, 16.0f);
        addView(textView, rxe.t(-2, -2, 19, 0, 0, 16, 0));
        ImageView imageView4 = new ImageView(context);
        this.n = imageView4;
        imageView4.setImageResource(2131232406);
        imageView4.setScaleType(scaleType);
        xtb.s(imageView4, zsb.h7, z06Var, PorterDuff.Mode.MULTIPLY);
        imageView4.setVisibility(8);
        addView(imageView4, rxe.o(50, -1));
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
            this.h.addListener(new fd5(this, (byte) 10));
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
        y16 y16Var = this.r;
        m8 m8Var = y16Var.H1;
        if (m8Var != null && m8Var.isShowing()) {
            y16Var.H1.d(true);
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
