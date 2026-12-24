package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class xab extends LinearLayout {
    public final int a;
    public final k0c b;
    public final mf0 c;
    public final xxa d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public xab(int i, k0c k0cVar, Context context) {
        super(context);
        this.a = i;
        this.b = k0cVar;
        setOrientation(0);
        mf0 mf0Var = new mf0(context);
        this.c = mf0Var;
        mf0Var.setRoundRadius(bm.M(46.0f));
        addView(mf0Var, o6f.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, o6f.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        xxa xxaVar = new xxa(context);
        this.d = xxaVar;
        int i2 = p0c.A6;
        r1c.W(xxaVar, i2, k0cVar);
        xxaVar.setTextSize(16);
        xxaVar.setTypeface(bm.o());
        xw7.i(xxaVar);
        linearLayout.addView(xxaVar, o6f.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        r1c.X(textView, i2, k0cVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView j = nu9.j(linearLayout, textView, o6f.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = j;
        int i3 = p0c.t6;
        r1c.X(j, i3, k0cVar);
        j.setTextSize(1, 14.0f);
        linearLayout.addView(j, o6f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, o6f.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        xu2.s(textView2, i2, k0cVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView j2 = nu9.j(linearLayout2, textView2, o6f.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = j2;
        r1c.X(j2, i3, k0cVar);
        j2.setTextSize(1, 13.0f);
        j2.setGravity(5);
        linearLayout2.addView(j2, o6f.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(bm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), p0c.h0);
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
