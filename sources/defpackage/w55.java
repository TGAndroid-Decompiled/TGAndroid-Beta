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
public final class w55 extends LinearLayout {
    public final br4 a;
    public final hn0 b;
    public final int c;
    public final f6c d;
    public int e;
    public int f;
    public final TextView h;
    public final v55 n;
    public boolean r;
    public float s;
    public ValueAnimator w;
    public cp4 x;

    public w55(Context context, f6c f6cVar, br4 br4Var, jn0 jn0Var, int i) {
        super(context);
        this.s = -1.0f;
        this.a = br4Var;
        this.c = i;
        hn0 c = jn0Var.c(this, pfe.l(f6cVar), false);
        c.s(cm.M(18.0f));
        c.r(i);
        this.b = c;
        setOrientation(1);
        setWillNotDraw(false);
        setPadding(cm.M(7.0f) + i, cm.M(2.0f) + i, cm.M(7.0f) + i, cm.M(7.0f) + i);
        setClickable(true);
        this.d = f6cVar;
        this.e = j6c.u0(j6c.A6, f6cVar);
        this.f = j6c.u0(j6c.s6, f6cVar);
        FrameLayout frameLayout = new FrameLayout(context);
        TextView textView = new TextView(context);
        this.h = textView;
        xv2.t(textView, 1, 13.0f);
        textView.setTextColor(this.f);
        textView.setText(on6.M0(2131745976, null));
        frameLayout.addView(textView, zdf.d(-2, -2.0f, 19, 5.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, zdf.o(-1, 30));
        v55 v55Var = new v55(context, (byte) 0);
        this.n = v55Var;
        addView(v55Var, zdf.o(-1, -2));
    }

    public final LinearLayout a() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding(cm.M(12.0f), 0, cm.M(12.0f), 0);
        linearLayout.setBackground(b());
        nkf.b(linearLayout, 0.04f, 1.5f);
        return linearLayout;
    }

    public final LayerDrawable b() {
        return new LayerDrawable(new Drawable[]{j6c.Y(cm.M(14.0f), j6c.p1(0.06f, this.e)), j6c.V(j6c.p1(0.1f, this.e), cm.M(14.0f), cm.M(14.0f))});
    }

    public final u55 c(String str) {
        u55 u55Var = new u55(getContext());
        u55Var.setTextSize(1, 14.0f);
        u55Var.setTypeface(cm.o());
        u55Var.setTextColor(this.e);
        u55Var.setText(str);
        return u55Var;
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
        if (motionEvent.getActionMasked() == 0 && !x9f.a(this, motionEvent, this.c)) {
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
        hn0 hn0Var = this.b;
        hn0Var.setBounds(0, 0, width, round);
        hn0Var.draw(canvas);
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
                ofFloat.addUpdateListener(new kg4(this, (byte) 14));
                this.w.setDuration(240L);
                this.w.setInterpolator(i83.h);
                this.w.start();
                return;
            }
        }
        this.s = i2;
        cp4 cp4Var = this.x;
        if (cp4Var != null) {
            cp4Var.run();
        }
    }
}
