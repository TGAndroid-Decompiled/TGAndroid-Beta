package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class y16 extends FrameLayout implements kvb {
    public final tta a;
    public final md0 b;
    public boolean c;
    public int d;
    public final z16 e;

    public y16(z16 z16Var, Context context) {
        super(context);
        this.e = z16Var;
        int i = svb.i6;
        this.d = svb.x0(null, i, false);
        tta ttaVar = new tta(context);
        this.a = ttaVar;
        ttaVar.setTextSize(16);
        ttaVar.setEllipsizeByGradient(true);
        ttaVar.setRightPadding(ul.M(68.0f));
        qwb.W(ttaVar, svb.j5, null);
        addView(ttaVar, n0f.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        md0 md0Var = new md0(context, false);
        this.b = md0Var;
        md0Var.a.a = true;
        md0Var.setStyle(11);
        md0Var.setAvatarsTextSize(ul.M(22.0f));
        addView(md0Var, n0f.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(svb.Y(svb.x0(null, i, false), 0, 4));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824);
        }
        this.c = true;
        tta ttaVar = this.a;
        ttaVar.setVisibility(8);
        super.onMeasure(i, i2);
        ttaVar.setVisibility(0);
        ttaVar.getLayoutParams().width = getMeasuredWidth();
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
            int x0 = svb.x0(null, svb.i6, false);
            if (x0 != this.d) {
                this.d = x0;
                svb.H1(getBackground(), x0, true);
                invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
