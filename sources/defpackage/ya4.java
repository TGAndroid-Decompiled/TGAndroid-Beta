package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class ya4 extends LinearLayout {
    public final r04 a;
    public final TextView b;
    public xa4 c;

    public ya4(Context context, z6c z6cVar) {
        super(context);
        setOrientation(0);
        r04 r04Var = new r04(context, z6cVar);
        this.a = r04Var;
        r04Var.setLines(1);
        r04Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new wa4(this)};
        r04Var.setInputType(16384);
        r04Var.setFilters(inputFilterArr);
        r04Var.setTextSize(1, 16.0f);
        f8c.X(r04Var, d7c.Fe, z6cVar);
        f8c.G(r04Var, d7c.Sc, z6cVar);
        f8c.C(r04Var, d7c.fg, z6cVar);
        int i = d7c.Ge;
        f8c.l(r04Var, 34, i, z6cVar);
        f8c.D(r04Var, i, z6cVar);
        f8c.l(r04Var, 30, d7c.He, z6cVar);
        f8c.l(r04Var, 36, d7c.gg, z6cVar);
        r04Var.setBackground(null);
        r04Var.setHint(uo6.M0(2131753432, null));
        r04Var.addTextChangedListener(new d7(this, (byte) 22));
        r04Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        f8c.X(textView, d7c.d5, z6cVar);
        if (uo6.a0) {
            LinearLayout.LayoutParams t = eff.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(r04Var, t);
            addView(textView, eff.t(-2, -2, 16, 0, 0, 20, 0));
            return;
        }
        addView(textView, eff.t(-2, -2, 16, 20, 0, 0, 0));
        addView(r04Var, eff.t(-1, -2, 16, 36, 0, 20, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), 1073741824));
    }

    public void setAfterTextChangedListener(xa4 xa4Var) {
        this.c = xa4Var;
    }

    public void setCount(int i) {
        this.b.setText(String.valueOf(i));
    }
}
