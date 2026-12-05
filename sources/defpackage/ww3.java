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
public final class ww3 extends FrameLayout {
    public ve0 a;
    public ve0 b;
    public Drawable c;
    public Drawable d;
    public final Drawable e;
    public Paint f;
    public RectF h;
    public final ViewGroup[] n;
    public final xw3 r;

    public ww3(xw3 xw3Var, Context context) {
        super(context);
        this.r = xw3Var;
        this.f = new Paint(1);
        this.h = new RectF();
        this.n = new ViewGroup[2];
        int i = 0;
        setWillNotDraw(false);
        setPadding(0, pl.M(24.0f), 0, pl.M(24.0f));
        LinearLayout i2 = io9.i(context, 1);
        addView(i2, j0f.e(-2, -2, 17));
        em1 em1Var = new em1(context);
        em1Var.setCustomText(ag6.M0(2131742368, null));
        i2.addView(em1Var, j0f.t(-2, -2, 17, 0, 0, 0, 4));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundResource(2131232892);
        i2.addView(linearLayout, j0f.t(-2, -2, 17, 10, 0, 10, 0));
        xw3Var.d = new ImageView(context);
        int i3 = xw3Var.x;
        if (i3 == 0) {
            while (i < 2) {
                this.n[i] = (ViewGroup) xw3Var.getParentActivity().getLayoutInflater().inflate(2131492957, (ViewGroup) null);
                linearLayout.addView(this.n[i], j0f.o(-1, -2));
                i++;
            }
            linearLayout.addView(xw3Var.d, j0f.r(218, 160, 17));
            xw3Var.d.setImageResource(2131231008);
        } else if (i3 == 1) {
            while (i < 2) {
                this.n[i] = (ViewGroup) xw3Var.getParentActivity().getLayoutInflater().inflate(2131492900, (ViewGroup) null);
                linearLayout.addView(this.n[i], j0f.o(160, -2));
                i++;
            }
            linearLayout.addView(xw3Var.d, j0f.r(160, 160, 17));
            xw3Var.d.setImageResource(2131231036);
        }
        a();
        this.e = lvb.W0(context, 2131231236, lvb.b7);
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ww3.a():void");
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ve0 ve0Var = this.a;
        if (ve0Var != null) {
            ve0Var.dispose();
            this.a = null;
        }
        ve0 ve0Var2 = this.b;
        if (ve0Var2 != null) {
            ve0Var2.dispose();
            this.b = null;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ww3.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(264.0f), 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final void dispatchSetPressed(boolean z) {
    }
}
