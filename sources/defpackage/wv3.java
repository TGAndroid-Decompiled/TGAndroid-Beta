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
public final class wv3 extends FrameLayout {
    public xe0 a;
    public xe0 b;
    public Drawable c;
    public Drawable d;
    public final Drawable e;
    public Paint f;
    public RectF h;
    public final ViewGroup[] n;
    public final xv3 r;

    public wv3(xv3 xv3Var, Context context) {
        super(context);
        this.r = xv3Var;
        this.f = new Paint(1);
        this.h = new RectF();
        this.n = new ViewGroup[2];
        int i = 0;
        setWillNotDraw(false);
        setPadding(0, hm.L(24.0f), 0, hm.L(24.0f));
        LinearLayout j = mk9.j(context, 1);
        addView(j, dve.e(-2, -2, 17));
        dm1 dm1Var = new dm1(context);
        dm1Var.setCustomText(nd6.M0(2131742468, null));
        j.addView(dm1Var, dve.t(-2, -2, 17, 0, 0, 0, 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(2131232885);
        j.addView(linearLayout, dve.t(-2, -2, 17, 10, 0, 10, 0));
        xv3Var.d = new ImageView(context);
        int i2 = xv3Var.x;
        if (i2 == 0) {
            while (i < 2) {
                this.n[i] = (ViewGroup) xv3Var.getParentActivity().getLayoutInflater().inflate(2131492957, (ViewGroup) null);
                linearLayout.addView(this.n[i], dve.o(-1, -2));
                i++;
            }
            linearLayout.addView(xv3Var.d, dve.r(218, 160, 17));
            xv3Var.d.setImageResource(2131231006);
        } else if (i2 == 1) {
            while (i < 2) {
                this.n[i] = (ViewGroup) xv3Var.getParentActivity().getLayoutInflater().inflate(2131492900, (ViewGroup) null);
                linearLayout.addView(this.n[i], dve.o(160, -2));
                i++;
            }
            linearLayout.addView(xv3Var.d, dve.r(160, 160, 17));
            xv3Var.d.setImageResource(2131231034);
        }
        a();
        this.e = brb.W0(context, 2131231234, brb.b7);
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wv3.a():void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xe0 xe0Var = this.a;
        if (xe0Var != null) {
            xe0Var.dispose();
            this.a = null;
        }
        xe0 xe0Var2 = this.b;
        if (xe0Var2 != null) {
            xe0Var2.dispose();
            this.b = null;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wv3.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(264.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void dispatchSetPressed(boolean z) {
    }
}
