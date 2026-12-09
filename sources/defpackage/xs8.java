package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class xs8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final ic6 c;
    public LinearLayout d;
    public final n28 e;
    public final ViewGroup f;
    public boolean h;
    public final ys8 n;

    public xs8(ys8 ys8Var, Context context, int i) {
        super(context);
        int i2;
        ub4 ub4Var;
        this.n = ys8Var;
        setOrientation(1);
        ut8 ut8Var = (ut8) ys8Var.j1.get(i);
        byte b = ut8Var.a;
        if (b == 0) {
            ?? uh0Var = new uh0(context, ys8Var.H0);
            uh0Var.b.setOnScrollListener(new rs8(ys8Var, (byte) 1));
            ub4Var = uh0Var;
        } else if (b != 14 && b != 28) {
            if (b == 5) {
                ub4Var = new gu8(context, ys8Var.a);
            } else if (b == 10) {
                ub4Var = new ms8(context, ys8Var.H0);
            } else {
                ub4Var = new roc(context, ys8Var.s1, ys8Var.a, ut8Var.a, ys8Var.H0);
            }
        } else {
            if (b == 28) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            ub4 ub4Var2 = new ub4(i2, ys8Var.H0, context);
            ub4Var2.b.setOnScrollListener(new rs8(ys8Var, (byte) 0));
            ub4Var = ub4Var2;
        }
        this.f = ub4Var;
        addView(ub4Var);
        this.e = ub4Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i3 = nwb.j5;
        bh4.w(textView, i3, ys8Var.H0, 1, 20.0f);
        addView(textView, k1f.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        ic6 ic6Var = new ic6(context, null);
        this.c = ic6Var;
        ic6Var.setGravity(1);
        ic6Var.setTextSize(1, 15.0f);
        lxb.X(ic6Var, i3, ys8Var.H0);
        if (!ys8Var.u1) {
            ic6Var.setLines(2);
        }
        addView(ic6Var, k1f.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.f) {
            if (view instanceof uh0) {
                setTranslationY(0.0f);
                return super.drawChild(canvas, view, j);
            }
            setTranslationY(this.n.B1);
            canvas.save();
            canvas.clipRect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        TextView textView = this.b;
        textView.setVisibility(0);
        ViewGroup viewGroup = this.f;
        boolean z = viewGroup instanceof uh0;
        ys8 ys8Var = this.n;
        if (z) {
            ((uh0) viewGroup).setTopOffset(ys8Var.B1);
        }
        viewGroup.getLayoutParams().height = ys8Var.p1;
        ic6 ic6Var = this.c;
        ic6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - bm.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = bm.M(16.0f);
            textView.setVisibility(8);
            ic6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
