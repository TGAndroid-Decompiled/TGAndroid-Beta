package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public abstract class z21 extends i31 {
    private y21 button;
    private int childrenMeasuredWidth;
    iwb resourcesProvider;
    public x31 timerView;
    private boolean wrapWidth;

    public z21(Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.resourcesProvider = iwbVar;
    }

    public y21 getButton() {
        return this.button;
    }

    @Override
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        y21 y21Var = this.button;
        if (y21Var != null && view != y21Var) {
            i2 = k10.A(12.0f, y21Var.getMeasuredWidth(), i2);
        }
        super.measureChildWithMargins(view, i, i2, i3, i4);
        if (view != this.button) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            this.childrenMeasuredWidth = Math.max(this.childrenMeasuredWidth, view.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        this.childrenMeasuredWidth = 0;
        if (this.wrapWidth) {
            i = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.button != null && View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            setMeasuredDimension(this.button.getMeasuredWidth() + this.childrenMeasuredWidth, getMeasuredHeight());
        }
    }

    public void setButton(y21 y21Var) {
        y21 y21Var2 = this.button;
        if (y21Var2 != null) {
            removeCallback(y21Var2);
            removeView(this.button);
        }
        this.button = y21Var;
        if (y21Var != null) {
            addCallback(y21Var);
            addView(y21Var, 0, k1f.h(-2.0f, -2.0f, 8388629));
        }
    }

    public void setTimer() {
        x31 x31Var = new x31(getContext(), this.resourcesProvider);
        this.timerView = x31Var;
        x31Var.b = 5000L;
        addView(x31Var, k1f.i(20.0f, 20.0f, 8388627, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public void setWrapWidth() {
        this.wrapWidth = true;
    }
}
