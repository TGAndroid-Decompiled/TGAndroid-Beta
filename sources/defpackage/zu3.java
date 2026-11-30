package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
public final class zu3 extends FrameLayout {
    public xd0 a;
    public xd0 b;
    public Drawable c;
    public Drawable d;
    public final Drawable e;
    public Paint f;
    public RectF h;
    public final ViewGroup[] n;
    public final av3 r;

    public zu3(av3 av3Var, Context context) {
        super(context);
        this.r = av3Var;
        this.f = new Paint(1);
        this.h = new RectF();
        this.n = new ViewGroup[2];
        int i = 0;
        setWillNotDraw(false);
        setPadding(0, gl.M(24.0f), 0, gl.M(24.0f));
        LinearLayout j = ck9.j(context, 1);
        addView(j, que.e(-2, -2, 17));
        fl1 fl1Var = new fl1(context);
        fl1Var.setCustomText(sc6.M0(2131742492, null));
        j.addView(fl1Var, que.t(-2, -2, 17, 0, 0, 0, 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(2131232887);
        j.addView(linearLayout, que.t(-2, -2, 17, 10, 0, 10, 0));
        av3Var.d = new ImageView(context);
        int i2 = av3Var.x;
        if (i2 == 0) {
            while (i < 2) {
                this.n[i] = (ViewGroup) av3Var.getParentActivity().getLayoutInflater().inflate(2131492957, (ViewGroup) null);
                linearLayout.addView(this.n[i], que.o(-1, -2));
                i++;
            }
            linearLayout.addView(av3Var.d, que.r(218, 160, 17));
            av3Var.d.setImageResource(2131231008);
        } else if (i2 == 1) {
            while (i < 2) {
                this.n[i] = (ViewGroup) av3Var.getParentActivity().getLayoutInflater().inflate(2131492900, (ViewGroup) null);
                linearLayout.addView(this.n[i], que.o(160, -2));
                i++;
            }
            linearLayout.addView(av3Var.d, que.r(160, 160, 17));
            av3Var.d.setImageResource(2131231036);
        }
        a();
        this.e = pqb.W0(context, 2131231236, pqb.b7);
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zu3.a():void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xd0 xd0Var = this.a;
        if (xd0Var != null) {
            xd0Var.dispose();
            this.a = null;
        }
        xd0 xd0Var2 = this.b;
        if (xd0Var2 != null) {
            xd0Var2.dispose();
            this.b = null;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zu3.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(264.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void dispatchSetPressed(boolean z) {
    }
}
