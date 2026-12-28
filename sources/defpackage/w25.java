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
public final class w25 extends LinearLayout {
    public final ae3 a;
    public final in0 b;
    public final int c;
    public final wie d;
    public int e;
    public int f;
    public final TextView h;
    public final v25 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public zk4 x;

    public w25(Context context, wie wieVar, ae3 ae3Var, kn0 kn0Var, int i) {
        super(context);
        this.s = -1.0f;
        this.a = ae3Var;
        this.c = i;
        in0 c = kn0Var.c(this, ksg.m(wieVar), false);
        c.s(nm.M(18.0f));
        c.r(i);
        this.b = c;
        setOrientation(1);
        setWillNotDraw(false);
        setPadding(nm.M(7.0f) + i, nm.M(2.0f) + i, nm.M(7.0f) + i, nm.M(7.0f) + i);
        setClickable(true);
        this.d = wieVar;
        this.e = aje.u0(aje.A6, wieVar);
        this.f = aje.u0(aje.s6, wieVar);
        FrameLayout frameLayout = new FrameLayout(context);
        TextView textView = new TextView(context);
        this.h = textView;
        du2.t(textView, 1, 13.0f);
        textView.setTextColor(this.f);
        textView.setText(ki6.M0(2131745934, null));
        frameLayout.addView(textView, nqh.d(-2, -2.0f, 19, 5.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, nqh.o(-1, 30));
        v25 v25Var = new v25(context, (byte) 0);
        this.n = v25Var;
        addView(v25Var, nqh.o(-1, -2));
    }

    public final LinearLayout a() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(nm.M(12.0f), 0, nm.M(12.0f), 0);
        linearLayout.setBackground(b());
        cxh.b(linearLayout, 0.04f, 1.5f);
        return linearLayout;
    }

    public final LayerDrawable b() {
        return new LayerDrawable(new Drawable[]{aje.Z(nm.M(14.0f), aje.q1(0.06f, this.e)), aje.W(aje.q1(0.1f, this.e), nm.M(14.0f), nm.M(14.0f))});
    }

    public final u25 c(String str) {
        u25 u25Var = new u25(getContext());
        u25Var.setTextSize(1, 14.0f);
        u25Var.setTypeface(nm.o());
        u25Var.setTextColor(this.e);
        u25Var.setText(str);
        return u25Var;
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
        if (motionEvent.getActionMasked() == 0 && !omh.a(this, motionEvent, this.c)) {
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
                ofFloat.addUpdateListener(new nd4(this, (byte) 16));
                this.w.setDuration(240L);
                this.w.setInterpolator(h63.h);
                this.w.start();
                return;
            }
        }
        this.s = i2;
        zk4 zk4Var = this.x;
        if (zk4Var != null) {
            zk4Var.run();
        }
    }
}
