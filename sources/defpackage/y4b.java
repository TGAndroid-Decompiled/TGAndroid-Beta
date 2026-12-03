package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class y4b extends LinearLayout {
    public final int a;
    public final stb b;
    public final bf0 c;
    public final ura d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public y4b(int i, stb stbVar, Context context) {
        super(context);
        this.a = i;
        this.b = stbVar;
        setOrientation(0);
        bf0 bf0Var = new bf0(context);
        this.c = bf0Var;
        bf0Var.setRoundRadius(pl.M(46.0f));
        addView(bf0Var, sye.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, sye.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        ura uraVar = new ura(context);
        this.d = uraVar;
        int i2 = wtb.G6;
        uub.W(uraVar, i2, stbVar);
        uraVar.setTextSize(16);
        uraVar.setTypeface(pl.o());
        es7.i(uraVar);
        linearLayout.addView(uraVar, sye.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        uub.X(textView, i2, stbVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView m = op8.m(linearLayout, textView, sye.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = m;
        int i3 = wtb.z6;
        uub.X(m, i3, stbVar);
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, sye.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        zt2.t(textView2, i2, stbVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView m2 = op8.m(linearLayout2, textView2, sye.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = m2;
        uub.X(m2, i3, stbVar);
        m2.setTextSize(1, 13.0f);
        m2.setGravity(5);
        linearLayout2.addView(m2, sye.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(pl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), wtb.j0);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(pl.M(f), 1073741824));
    }
}
