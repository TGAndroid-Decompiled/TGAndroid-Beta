package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class x4b extends LinearLayout {
    public final int a;
    public final rtb b;
    public final af0 c;
    public final tra d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public x4b(int i, rtb rtbVar, Context context) {
        super(context);
        this.a = i;
        this.b = rtbVar;
        setOrientation(0);
        af0 af0Var = new af0(context);
        this.c = af0Var;
        af0Var.setRoundRadius(ol.M(46.0f));
        addView(af0Var, sye.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, sye.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        tra traVar = new tra(context);
        this.d = traVar;
        int i2 = wtb.G6;
        uub.W(traVar, i2, rtbVar);
        traVar.setTextSize(16);
        traVar.setTypeface(ol.o());
        ds7.i(traVar);
        linearLayout.addView(traVar, sye.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        uub.X(textView, i2, rtbVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView m = np8.m(linearLayout, textView, sye.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = m;
        int i3 = wtb.z6;
        uub.X(m, i3, rtbVar);
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, sye.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        ig4.w(textView2, i2, rtbVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView m2 = np8.m(linearLayout2, textView2, sye.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = m2;
        uub.X(m2, i3, rtbVar);
        m2.setTextSize(1, 13.0f);
        m2.setGravity(5);
        linearLayout2.addView(m2, sye.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(ol.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), wtb.j0);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(ol.M(f), 1073741824));
    }
}
