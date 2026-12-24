package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class y19 extends LinearLayout {
    public int a;
    public final TextView b;
    public final vj6 c;
    public LinearLayout d;
    public final nb8 e;
    public final ViewGroup f;
    public boolean h;
    public final z19 n;

    public y19(z19 z19Var, Context context, int i) {
        super(context);
        int i2;
        bh4 bh4Var;
        this.n = z19Var;
        setOrientation(1);
        w29 w29Var = (w29) z19Var.m1.get(i);
        byte b = w29Var.a;
        if (b == 0) {
            ?? hj0Var = new hj0(context, z19Var.K0);
            hj0Var.b.setOnScrollListener(new s19(z19Var, (byte) 1));
            bh4Var = hj0Var;
        } else if (b != 14 && b != 28) {
            if (b == 5) {
                bh4Var = new h39(context, z19Var.a);
            } else if (b == 10) {
                bh4Var = new m19(context, z19Var.K0);
            } else {
                bh4Var = new c3d(context, z19Var.v1, z19Var.a, w29Var.a, z19Var.K0);
            }
        } else {
            if (b == 28) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            bh4 bh4Var2 = new bh4(i2, z19Var.K0, context);
            bh4Var2.b.setOnScrollListener(new s19(z19Var, (byte) 0));
            bh4Var = bh4Var2;
        }
        this.f = bh4Var;
        addView(bh4Var);
        this.e = bh4Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i3 = l8c.d5;
        rl4.w(textView, i3, z19Var.K0, 1, 20.0f);
        addView(textView, mgf.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        vj6 vj6Var = new vj6(context, null);
        this.c = vj6Var;
        vj6Var.setGravity(1);
        vj6Var.setTextSize(1, 15.0f);
        n9c.X(vj6Var, i3, z19Var.K0);
        if (!z19Var.x1) {
            vj6Var.setLines(2);
        }
        addView(vj6Var, mgf.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.f) {
            if (view instanceof hj0) {
                setTranslationY(0.0f);
                return super.drawChild(canvas, view, j);
            }
            setTranslationY(this.n.E1);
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
        boolean z = viewGroup instanceof hj0;
        z19 z19Var = this.n;
        if (z) {
            ((hj0) viewGroup).setTopOffset(z19Var.E1);
        }
        viewGroup.getLayoutParams().height = z19Var.s1;
        vj6 vj6Var = this.c;
        vj6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - cn.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = cn.M(16.0f);
            textView.setVisibility(8);
            vj6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
