package defpackage;

import android.content.Context;
import android.text.InputFilter;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class w64 extends LinearLayout {
    public final vw3 a;
    public final TextView b;
    public v64 c;

    public w64(Context context, rxb rxbVar) {
        super(context);
        setOrientation(0);
        vw3 vw3Var = new vw3(context, rxbVar);
        this.a = vw3Var;
        vw3Var.setLines(1);
        vw3Var.setSingleLine(true);
        InputFilter[] inputFilterArr = {new u64(this)};
        vw3Var.setInputType(16384);
        vw3Var.setFilters(inputFilterArr);
        vw3Var.setTextSize(1, 16.0f);
        xyb.X(vw3Var, vxb.Fe, rxbVar);
        xyb.G(vw3Var, vxb.Sc, rxbVar);
        xyb.C(vw3Var, vxb.fg, rxbVar);
        int i = vxb.Ge;
        xyb.l(vw3Var, 34, i, rxbVar);
        xyb.D(vw3Var, i, rxbVar);
        xyb.l(vw3Var, 30, vxb.He, rxbVar);
        xyb.l(vw3Var, 36, vxb.gg, rxbVar);
        vw3Var.setBackground(null);
        vw3Var.setHint(fi6.M0(2131753464, null));
        vw3Var.addTextChangedListener(new d7(this, (byte) 21));
        vw3Var.setImeOptions(6);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        xyb.X(textView, vxb.d5, rxbVar);
        if (fi6.a0) {
            LinearLayout.LayoutParams t = x2f.t(-1, -2, 16, 20, 0, 36, 0);
            t.weight = 1.0f;
            addView(vw3Var, t);
            addView(textView, x2f.t(-2, -2, 16, 0, 0, 20, 0));
            return;
        }
        addView(textView, x2f.t(-2, -2, 16, 20, 0, 0, 0));
        addView(vw3Var, x2f.t(-1, -2, 16, 36, 0, 20, 0));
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
