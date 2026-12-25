package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class whb extends LinearLayout {
    public final int a;
    public final z6c b;
    public final yg0 c;
    public final q4b d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public boolean r;
    public boolean s;

    public whb(int i, z6c z6cVar, Context context) {
        super(context);
        this.a = i;
        this.b = z6cVar;
        setOrientation(0);
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(46.0f));
        addView(yg0Var, eff.q(46, 46, 0.0f, 19, 13, 0, 13, 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, eff.q(-1, -2, 1.0f, 16, 0, 0, 0, 0));
        q4b q4bVar = new q4b(context);
        this.d = q4bVar;
        int i2 = d7c.A6;
        f8c.W(q4bVar, i2, z6cVar);
        q4bVar.setTextSize(16);
        q4bVar.setTypeface(cn.o());
        v28.i(q4bVar);
        linearLayout.addView(q4bVar, eff.k(0.0f, 0.0f, 0.0f, 2.0f, -1, -2));
        TextView textView = new TextView(context);
        this.e = textView;
        f8c.X(textView, i2, z6cVar);
        textView.setTextSize(1, 13.0f);
        textView.setVisibility(8);
        TextView l = hd9.l(linearLayout, textView, eff.k(0.0f, 0.0f, 0.0f, 1.0f, -1, -2), context);
        this.f = l;
        int i3 = d7c.t6;
        f8c.X(l, i3, z6cVar);
        l.setTextSize(1, 14.0f);
        linearLayout.addView(l, eff.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        addView(linearLayout2, eff.q(-2, -2, 0.0f, 16, 0, 0, 18, 0));
        TextView textView2 = new TextView(context);
        this.h = textView2;
        pl4.w(textView2, i2, z6cVar, 1, 16.0f);
        textView2.setGravity(5);
        TextView l2 = hd9.l(linearLayout2, textView2, eff.t(-1, -2, 5, 0, 0, 0, 1), context);
        this.n = l2;
        f8c.X(l2, i3, z6cVar);
        l2.setTextSize(1, 13.0f);
        l2.setGravity(5);
        linearLayout2.addView(l2, eff.t(-1, -2, 5, 0, 0, 0, 0));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            canvas.drawRect(cn.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), d7c.h0);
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
        super.onMeasure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(cn.M(f), 1073741824));
    }
}
