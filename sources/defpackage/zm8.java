package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class zm8 extends LinearLayout {
    public int a;
    public final TextView b;
    public final s76 c;
    public LinearLayout d;
    public final sw7 e;
    public final ViewGroup f;
    public boolean h;
    public final an8 n;

    public zm8(an8 an8Var, Context context, int i) {
        super(context);
        int i2;
        v94 v94Var;
        this.n = an8Var;
        setOrientation(1);
        xn8 xn8Var = (xn8) an8Var.n1.get(i);
        byte b = xn8Var.a;
        if (b == 0) {
            ?? lg0Var = new lg0(context, an8Var.J0);
            lg0Var.b.setOnScrollListener(new tm8(an8Var, (byte) 1));
            v94Var = lg0Var;
        } else if (b != 14 && b != 28) {
            if (b == 5) {
                v94Var = new io8(context, an8Var.a);
            } else if (b == 10) {
                v94Var = new nm8(context, an8Var.J0);
            } else {
                v94Var = new pic(context, an8Var.w1, an8Var.a, xn8Var.a, an8Var.J0);
            }
        } else {
            if (b == 28) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            v94 v94Var2 = new v94(i2, an8Var.J0, context);
            v94Var2.b.setOnScrollListener(new tm8(an8Var, (byte) 0));
            v94Var = v94Var2;
        }
        this.f = v94Var;
        addView(v94Var);
        this.e = v94Var;
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setGravity(1);
        int i3 = pqb.j5;
        me4.w(textView, i3, an8Var.J0, 1, 20.0f);
        addView(textView, que.d(-1, -2.0f, 0, 21.0f, 20.0f, 21.0f, 0.0f));
        s76 s76Var = new s76(context, null);
        this.c = s76Var;
        s76Var.setGravity(1);
        s76Var.setTextSize(1, 15.0f);
        nrb.X(s76Var, i3, an8Var.J0);
        if (!an8Var.y1) {
            s76Var.setLines(2);
        }
        addView(s76Var, que.t(-1, -2, 1, 21, 10, 21, 16));
        setImportantForAccessibility(2);
        setClipChildren(false);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.f) {
            if (view instanceof lg0) {
                setTranslationY(0.0f);
                return super.drawChild(canvas, view, j);
            }
            setTranslationY(this.n.F1);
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
        boolean z = viewGroup instanceof lg0;
        an8 an8Var = this.n;
        if (z) {
            ((lg0) viewGroup).setTopOffset(an8Var.F1);
        }
        viewGroup.getLayoutParams().height = an8Var.t1;
        s76 s76Var = this.c;
        s76Var.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
        if (this.h) {
            viewGroup.getLayoutParams().height = getMeasuredHeight() - gl.M(16.0f);
            ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).bottomMargin = gl.M(16.0f);
            textView.setVisibility(8);
            s76Var.setVisibility(8);
            super.onMeasure(i, i2);
        }
    }
}
