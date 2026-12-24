package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public abstract class w21 extends f31 {
    private v21 button;
    private int childrenMeasuredWidth;
    k0c resourcesProvider;
    public u31 timerView;
    private boolean wrapWidth;

    public w21(Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.resourcesProvider = k0cVar;
    }

    public v21 getButton() {
        return this.button;
    }

    @Override
    public void measureChildWithMargins(View view, int i, int i2, int i3, int i4) {
        v21 v21Var = this.button;
        if (v21Var != null && view != v21Var) {
            i2 = xr1.k(12.0f, v21Var.getMeasuredWidth(), i2);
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

    public void setButton(v21 v21Var) {
        v21 v21Var2 = this.button;
        if (v21Var2 != null) {
            removeCallback(v21Var2);
            removeView(this.button);
        }
        this.button = v21Var;
        if (v21Var != null) {
            addCallback(v21Var);
            addView(v21Var, 0, o6f.h(-2.0f, -2.0f, 8388629));
        }
    }

    public void setTimer() {
        u31 u31Var = new u31(getContext(), this.resourcesProvider);
        this.timerView = u31Var;
        u31Var.b = 5000L;
        addView(u31Var, o6f.i(20.0f, 20.0f, 8388627, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public void setWrapWidth() {
        this.wrapWidth = true;
    }
}
