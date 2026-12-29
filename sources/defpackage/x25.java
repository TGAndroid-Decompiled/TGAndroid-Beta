package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class x25 extends LinearLayout {
    public final be3 a;
    public final in0 b;
    public final int c;
    public final ule d;
    public int e;
    public int f;
    public final TextView h;
    public final w25 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public al4 x;

    public x25(Context context, ule uleVar, be3 be3Var, kn0 kn0Var, int i) {
        super(context);
        this.s = -1.0f;
        this.a = be3Var;
        this.c = i;
        in0 c = kn0Var.c(this, awg.m(uleVar), false);
        c.s(nm.M(18.0f));
        c.r(i);
        this.b = c;
        setOrientation(1);
        setWillNotDraw(false);
        setPadding(nm.M(7.0f) + i, nm.M(2.0f) + i, nm.M(7.0f) + i, nm.M(7.0f) + i);
        setClickable(true);
        this.d = uleVar;
        this.e = yle.u0(yle.A6, uleVar);
        this.f = yle.u0(yle.s6, uleVar);
        FrameLayout frameLayout = new FrameLayout(context);
        TextView textView = new TextView(context);
        this.h = textView;
        eu2.t(textView, 1, 13.0f);
        textView.setTextColor(this.f);
        textView.setText(fj6.M0(2131745901, null));
        frameLayout.addView(textView, euh.d(-2, -2.0f, 19, 5.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, euh.o(-1, 30));
        w25 w25Var = new w25(context, (byte) 0);
        this.n = w25Var;
        addView(w25Var, euh.o(-1, -2));
    }

    public final LinearLayout a() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        linearLayout.setBackground(b());
        u0i.b(linearLayout, 0.04f, 1.5f);
        return linearLayout;
    }

    public final LayerDrawable b() {
        return new LayerDrawable(new Drawable[]{yle.Z(nm.M(14.0f), yle.q1(0.06f, this.e)), yle.W(yle.q1(0.1f, this.e), nm.M(14.0f), nm.M(14.0f))});
    }

    public final v25 c(String str) {
        v25 v25Var = new v25(getContext());
        v25Var.setTextSize(1, 14.0f);
        v25Var.setTypeface(nm.o());
        v25Var.setTextColor(this.e);
        v25Var.setText(str);
        return v25Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float width = getWidth();
        float f = this.s;
        if (f < 0.0f) {
            f = getHeight();
        }
        canvas.clipRect(0.0f, 0.0f, width, f);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0 && !bqh.a(this, motionEvent, this.c)) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int round;
        int width = getWidth();
        float f = this.s;
        if (f < 0.0f) {
            round = getHeight();
        } else {
            round = Math.round(f);
        }
        in0 in0Var = this.b;
        in0Var.setBounds(0, 0, width, round);
        in0Var.draw(canvas);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (this.r && i4 > 0) {
            float f = this.s;
            if (f >= 0.0f) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, i2);
                this.w = ofFloat;
                ofFloat.addUpdateListener(new od4(this, (byte) 16));
                this.w.setDuration(240L);
                this.w.setInterpolator(i63.h);
                this.w.start();
                return;
            }
        }
        this.s = i2;
        al4 al4Var = this.x;
        if (al4Var != null) {
            al4Var.run();
        }
    }
}
