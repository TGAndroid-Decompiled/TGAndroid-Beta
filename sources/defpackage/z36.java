package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class z36 extends FrameLayout implements vxb {
    public final vva a;
    public final sd0 b;
    public boolean c;
    public int d;
    public final a46 e;

    public z36(a46 a46Var, Context context) {
        super(context);
        this.e = a46Var;
        int i = cyb.c6;
        this.d = cyb.v0(null, i, false);
        vva vvaVar = new vva(context);
        this.a = vvaVar;
        vvaVar.setTextSize(16);
        vvaVar.setEllipsizeByGradient(true);
        vvaVar.setRightPadding(bm.M(68.0f));
        ezb.W(vvaVar, cyb.d5, null);
        addView(vvaVar, h3f.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        sd0 sd0Var = new sd0(context, false);
        this.b = sd0Var;
        sd0Var.a.a = true;
        sd0Var.setStyle(11);
        sd0Var.setAvatarsTextSize(bm.M(22.0f));
        addView(sd0Var, h3f.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(cyb.V(cyb.v0(null, i, false), 0, 4));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        this.c = true;
        vva vvaVar = this.a;
        vvaVar.setVisibility(8);
        super.onMeasure(i, i2);
        vvaVar.setVisibility(0);
        vvaVar.getLayoutParams().width = getMeasuredWidth();
        this.c = false;
        this.e.g();
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.c) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final void updateColors() {
        try {
            int v0 = cyb.v0(null, cyb.c6, false);
            if (v0 != this.d) {
                this.d = v0;
                cyb.F1(getBackground(), v0, true);
                invalidate();
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
