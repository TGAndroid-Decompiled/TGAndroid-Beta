package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class x05 extends FrameLayout {
    public final r05 a;
    public final t05 b;
    public final z05 c;

    public x05(z05 z05Var, Context context) {
        super(context);
        int i = z05Var.y1;
        this.c = z05Var;
        Object obj = z05.N1;
        r05 r05Var = new r05(context, z05Var.H0);
        this.a = r05Var;
        addView(r05Var, j3f.d(18, 18.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(z05Var.x1);
        textView.setText(ii6.M0(2131745304, null));
        addView(textView, j3f.d(-2, -2.0f, 19, 54.0f, 0.0f, 0.0f, 0.0f));
        if (z05Var.n1 != Integer.MAX_VALUE) {
            r05Var.setVisibility(8);
            textView.setVisibility(8);
        }
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(i);
        textView2.setGravity(16);
        textView2.setPadding(bm.M(8.0f), 0, bm.M(14.0f), 0);
        textView2.setText(ii6.M0(2131745777, null));
        textView2.setOnClickListener(new vh3(this, (byte) 25));
        addView(textView2, j3f.d(-2, -1.0f, 5, 0.0f, 0.0f, 6.0f, 0.0f));
        textView2.setVisibility(z05Var.B0() ? 0 : 8);
        t05 t05Var = this.b;
        if (t05Var == null) {
            t05 t05Var2 = new t05(i);
            this.b = t05Var2;
            t05Var2.b(z05Var.w1, false);
            this.b.setBounds(0, 0, bm.M(18.0f), bm.M(18.0f));
            textView2.setCompoundDrawables(null, null, this.b, null);
            textView2.setCompoundDrawablePadding(bm.M(2.0f));
            return;
        }
        t05Var.b(z05Var.w1, false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }
}
