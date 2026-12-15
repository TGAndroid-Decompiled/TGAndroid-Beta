package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class y8b extends LinearLayout {
    public final int a;
    public final rxb b;
    public final mf0 c;
    public final sva d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public y8b(int i, rxb rxbVar, Context context) {
        super(context);
        this.a = i;
        this.b = rxbVar;
        setOrientation(0);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(46.0f));
        addView(mf0Var, x2f.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, x2f.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        sva svaVar = new sva(context);
        this.d = svaVar;
        int i2 = vxb.A6;
        xyb.W(svaVar, i2, rxbVar);
        svaVar.setTextSize(16);
        svaVar.setTypeface(bm.o());
        ov7.i(svaVar);
        linearLayout.addView(svaVar, x2f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        xyb.X(textView, i2, rxbVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView m = zs8.m(linearLayout, textView, x2f.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = m;
        int i3 = vxb.t6;
        xyb.X(m, i3, rxbVar);
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, x2f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, x2f.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        zu2.s(textView2, i2, rxbVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView m2 = zs8.m(linearLayout2, textView2, x2f.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = m2;
        xyb.X(m2, i3, rxbVar);
        m2.setTextSize(1, 13.0f);
        m2.setGravity(5);
        linearLayout2.addView(m2, x2f.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(bm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), vxb.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824);
        if (this.r) {
            f = 68.0f;
        } else {
            f = 58.0f;
        }
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(bm.M(f), 1073741824));
    }
}
