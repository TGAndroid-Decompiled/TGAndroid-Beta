package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class w64 extends LinearLayout {
    public final zw3 a;
    public final TextView b;
    public v64 c;

    public w64(Context context, k0c k0cVar) {
        super(context);
        setOrientation(0);
        zw3 zw3Var = new zw3(context, k0cVar);
        this.a = zw3Var;
        zw3Var.setLines(1);
        zw3Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new u64(this)};
        zw3Var.setInputType(16384);
        zw3Var.setFilters(inputFilterArr);
        zw3Var.setTextSize(1, 16.0f);
        r1c.X(zw3Var, p0c.Fe, k0cVar);
        r1c.G(zw3Var, p0c.Sc, k0cVar);
        r1c.C(zw3Var, p0c.fg, k0cVar);
        int i = p0c.Ge;
        r1c.l(zw3Var, 34, i, k0cVar);
        r1c.D(zw3Var, i, k0cVar);
        r1c.l(zw3Var, 30, p0c.He, k0cVar);
        r1c.l(zw3Var, 36, p0c.gg, k0cVar);
        zw3Var.setBackground(null);
        zw3Var.setHint(wi6.M0(2131753464, null));
        zw3Var.addTextChangedListener(new d7(this, (byte) 21));
        zw3Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        r1c.X(textView, p0c.d5, k0cVar);
        if (wi6.a0) {
            LinearLayout.LayoutParams t = o6f.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(zw3Var, t);
            addView(textView, o6f.t(-2, -2, 16, 0, 0, 20, 0));
            return;
        }
        addView(textView, o6f.t(-2, -2, 16, 20, 0, 0, 0));
        addView(zw3Var, o6f.t(-1, -2, 16, 36, 0, 20, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), 1073741824));
    }

    public void setAfterTextChangedListener(v64 v64Var) {
        this.c = v64Var;
    }

    public void setCount(int i) {
        this.b.setText(String.valueOf(i));
    }
}
