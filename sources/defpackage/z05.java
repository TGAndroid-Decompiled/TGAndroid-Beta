package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class z05 extends FrameLayout {
    public final t05 a;
    public final v05 b;
    public final b15 c;

    public z05(b15 b15Var, Context context) {
        super(context);
        int i = b15Var.y1;
        this.c = b15Var;
        Object obj = b15.N1;
        t05 t05Var = new t05(context, b15Var.H0);
        this.a = t05Var;
        addView(t05Var, l3f.d(18, 18.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(b15Var.x1);
        textView.setText(ki6.M0(2131745304, null));
        addView(textView, l3f.d(-2, -2.0f, 19, 54.0f, 0.0f, 0.0f, 0.0f));
        if (b15Var.n1 != Integer.MAX_VALUE) {
            t05Var.setVisibility(8);
            textView.setVisibility(8);
        }
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(i);
        textView2.setGravity(16);
        textView2.setPadding(bm.M(8.0f), 0, bm.M(14.0f), 0);
        textView2.setText(ki6.M0(2131745777, null));
        textView2.setOnClickListener(new vh3(this, (byte) 25));
        addView(textView2, l3f.d(-2, -1.0f, 5, 0.0f, 0.0f, 6.0f, 0.0f));
        textView2.setVisibility(b15Var.B0() ? 0 : 8);
        v05 v05Var = this.b;
        if (v05Var == null) {
            v05 v05Var2 = new v05(i);
            this.b = v05Var2;
            v05Var2.b(b15Var.w1, false);
            this.b.setBounds(0, 0, bm.M(18.0f), bm.M(18.0f));
            textView2.setCompoundDrawables(null, null, this.b, null);
            textView2.setCompoundDrawablePadding(bm.M(2.0f));
            return;
        }
        v05Var.b(b15Var.w1, false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }
}
