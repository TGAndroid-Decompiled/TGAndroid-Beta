package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class xgb extends LinearLayout {
    public final int a;
    public final f6c b;
    public final xf0 c;
    public final t3b d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public xgb(int i, f6c f6cVar, Context context) {
        super(context);
        this.a = i;
        this.b = f6cVar;
        setOrientation(0);
        xf0 xf0Var = new xf0(context);
        this.c = xf0Var;
        xf0Var.setRoundRadius(cm.M(46.0f));
        addView(xf0Var, zdf.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, zdf.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        t3b t3bVar = new t3b(context);
        this.d = t3bVar;
        int i2 = j6c.A6;
        m7c.W(t3bVar, i2, f6cVar);
        t3bVar.setTextSize(16);
        t3bVar.setTypeface(cm.o());
        v18.i(t3bVar);
        linearLayout.addView(t3bVar, zdf.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        m7c.X(textView, i2, f6cVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView m = wz8.m(linearLayout, textView, zdf.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = m;
        int i3 = j6c.t6;
        m7c.X(m, i3, f6cVar);
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, zdf.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        nk4.w(textView2, i2, f6cVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView m2 = wz8.m(linearLayout2, textView2, zdf.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = m2;
        m7c.X(m2, i3, f6cVar);
        m2.setTextSize(1, 13.0f);
        m2.setGravity(5);
        linearLayout2.addView(m2, zdf.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(cm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), j6c.h0);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(cm.M(f), 1073741824));
    }
}
