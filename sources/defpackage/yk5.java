package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public abstract class yk5 extends FrameLayout {
    public int a;
    public ym5 b;
    public rl5 c;
    public cg2 d;
    public boolean e;
    public final boolean f;

    public yk5(Context context, boolean z) {
        super(context);
        this.f = z;
    }

    public float getItemHeight() {
        int measuredHeight;
        ym5 ym5Var = this.b;
        if (ym5Var != null) {
            measuredHeight = ym5Var.F();
        } else {
            measuredHeight = getMeasuredHeight();
        }
        return measuredHeight;
    }

    public cg2 getParticipant() {
        return this.d;
    }

    public rl5 getRenderer() {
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
        if (rk5.t5) {
            f = 3.0f;
        } else {
            f = 2.0f;
        }
        int M = cm.q.x - (cm.M(14.0f) << 1);
        if (rk5.t5) {
            i3 = -cm.M(90.0f);
        } else {
            i3 = 0;
        }
        float f3 = M + i3;
        if (rk5.u5) {
            f2 = f3 / 2.0f;
        } else {
            f2 = f3 / f;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (f2 + cm.M(4.0f)), 1073741824));
    }

    public void setRenderer(rl5 rl5Var) {
        this.c = rl5Var;
    }
}
