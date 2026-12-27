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
public final class x65 extends LinearLayout {
    public final zo4 a;
    public final eo0 b;
    public final int c;
    public final krd d;
    public int e;
    public int f;
    public final TextView h;
    public final w65 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public bp4 x;

    public x65(Context context, krd krdVar, zo4 zo4Var, go0 go0Var, int i) {
        super(context);
        this.s = -1.0f;
        this.a = zo4Var;
        this.c = i;
        eo0 c = go0Var.c(this, r1g.m(krdVar), false);
        c.s(an.M(18.0f));
        c.r(i);
        this.b = c;
        setOrientation(1);
        setWillNotDraw(false);
        setPadding(an.M(7.0f) + i, an.M(2.0f) + i, an.M(7.0f) + i, an.M(7.0f) + i);
        setClickable(true);
        this.d = krdVar;
        this.e = ord.u0(ord.A6, krdVar);
        this.f = ord.u0(ord.s6, krdVar);
        FrameLayout frameLayout = new FrameLayout(context);
        TextView textView = new TextView(context);
        this.h = textView;
        sw2.t(textView, 1, 13.0f);
        textView.setTextColor(this.f);
        textView.setText(qo6.M0(2131745934, null));
        frameLayout.addView(textView, tzg.d(-2, -2.0f, 19, 5.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, tzg.o(-1, 30));
        w65 w65Var = new w65(context, (byte) 0);
        this.n = w65Var;
        addView(w65Var, tzg.o(-1, -2));
    }

    public final LinearLayout a() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(an.M(12.0f), 0, an.M(12.0f), 0);
        linearLayout.setBackground(b());
        m6h.b(linearLayout, 0.04f, 1.5f);
        return linearLayout;
    }

    public final LayerDrawable b() {
        return new LayerDrawable(new Drawable[]{ord.Z(an.M(14.0f), ord.q1(0.06f, this.e)), ord.W(ord.q1(0.1f, this.e), an.M(14.0f), an.M(14.0f))});
    }

    public final v65 c(String str) {
        v65 v65Var = new v65(getContext());
        v65Var.setTextSize(1, 14.0f);
        v65Var.setTypeface(an.o());
        v65Var.setTextColor(this.e);
        v65Var.setText(str);
        return v65Var;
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
        if (motionEvent.getActionMasked() == 0 && !tvg.a(this, motionEvent, this.c)) {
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
        eo0 eo0Var = this.b;
        eo0Var.setBounds(0, 0, width, round);
        eo0Var.draw(canvas);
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
                ofFloat.addUpdateListener(new gh4(this, (byte) 16));
                this.w.setDuration(240L);
                this.w.setInterpolator(d93.h);
                this.w.start();
                return;
            }
        }
        this.s = i2;
        bp4 bp4Var = this.x;
        if (bp4Var != null) {
            bp4Var.run();
        }
    }
}
