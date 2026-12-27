package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public abstract class wl5 extends FrameLayout {
    public int a;
    public wn5 b;
    public pm5 c;
    public xg2 d;
    public boolean e;
    public final boolean f;

    public wl5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        int measuredHeight;
        wn5 wn5Var = this.b;
        if (wn5Var != null) {
            measuredHeight = wn5Var.F();
        } else {
            measuredHeight = getMeasuredHeight();
        }
        return measuredHeight;
    }

    public xg2 getParticipant() {
        return this.d;
    }

    public pm5 getRenderer() {
        return this.c;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int i3;
        float f2;
        if (this.f) {
            ((View) getParent()).getMeasuredWidth();
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.b.F(), 1073741824));
            return;
        }
        if (pl5.t5) {
            f = 3.0f;
        } else {
            f = 2.0f;
        }
        int M = an.q.x - (an.M(14.0f) << 1);
        if (pl5.t5) {
            i3 = -an.M(90.0f);
        } else {
            i3 = 0;
        }
        float f3 = M + i3;
        if (pl5.u5) {
            f2 = f3 / 2.0f;
        } else {
            f2 = f3 / f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (f2 + an.M(4.0f)), 1073741824));
    }

    public void setRenderer(pm5 pm5Var) {
        this.c = pm5Var;
    }
}
