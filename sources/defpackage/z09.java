package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class z09 extends LinearLayout {
    public int a;
    public final TextView b;
    public final tj6 c;
    public LinearLayout d;
    public final oa8 e;
    public final ViewGroup f;
    public boolean h;
    public final a19 n;

    public z09(a19 a19Var, Context context, int i) {
        super(context);
        int i2;
        zg4 zg4Var;
        this.n = a19Var;
        setOrientation(1);
        w19 w19Var = (w19) a19Var.m1.get(i);
        byte b = w19Var.a;
        if (b == 0) {
            ?? hj0Var = new hj0(context, a19Var.K0);
            hj0Var.b.setOnScrollListener(new t09(a19Var, (byte) 1));
            zg4Var = hj0Var;
        } else if (b != 14 && b != 28) {
            if (b == 5) {
                zg4Var = new h29(context, a19Var.a);
            } else if (b == 10) {
                zg4Var = new n09(context, a19Var.K0);
            } else {
                zg4Var = new r1d(context, a19Var.v1, a19Var.a, w19Var.a, a19Var.K0);
            }
        } else {
            if (b == 28) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            zg4 zg4Var2 = new zg4(i2, a19Var.K0, context);
            zg4Var2.b.setOnScrollListener(new t09(a19Var, (byte) 0));
            zg4Var = zg4Var2;
        }
        this.f = zg4Var;
        addView(zg4Var);
        this.e = zg4Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i3 = d7c.d5;
        pl4.w(textView, i3, a19Var.K0, 1, 20.0f);
        addView(textView, eff.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        tj6 tj6Var = new tj6(context, null);
        this.c = tj6Var;
        tj6Var.setGravity(1);
        tj6Var.setTextSize(1, 15.0f);
        f8c.X(tj6Var, i3, a19Var.K0);
        if (!a19Var.x1) {
            tj6Var.setLines(2);
        }
        addView(tj6Var, eff.t(-1, -2, 1, 21, 10, 21, 16));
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
        a19 a19Var = this.n;
        if (z) {
            ((hj0) viewGroup).setTopOffset(a19Var.E1);
        }
        viewGroup.getLayoutParams().height = a19Var.s1;
        tj6 tj6Var = this.c;
        tj6Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - cn.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = cn.M(16.0f);
            textView.setVisibility(8);
            tj6Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
