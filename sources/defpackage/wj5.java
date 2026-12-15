package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class wj5 extends LinearLayout implements zxb {
    public final yw3 a;
    public boolean b;
    public int c;
    public uj5 d;
    public String e;
    public final vj5 f;
    public final zj5 h;

    public wj5(zj5 zj5Var, Context context) {
        super(context);
        this.h = zj5Var;
        this.f = new vj5(this);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        izb.X(textView, gyb.d5, null);
        textView.setText("t.me/addemoji/");
        yw3 yw3Var = new yw3(context, null);
        this.a = yw3Var;
        yw3Var.setLines(1);
        yw3Var.setSingleLine(true);
        yw3Var.setInputType(16384);
        yw3Var.setTextSize(1, 16.0f);
        izb.X(yw3Var, gyb.Fe, null);
        izb.G(yw3Var, gyb.Sc, null);
        izb.C(yw3Var, gyb.fg, null);
        int i = gyb.Ge;
        izb.l(yw3Var, 34, i, null);
        izb.D(yw3Var, i, null);
        izb.l(yw3Var, 30, gyb.He, null);
        izb.l(yw3Var, 36, gyb.gg, null);
        yw3Var.setBackground(null);
        yw3Var.setHint(ki6.M0(2131754426, null));
        addView(textView, l3f.t(-2, -2, 16, 20, 0, 0, 0));
        addView(yw3Var, l3f.t(-1, -2, 16, -4, 0, 0, 0));
        izb.h(gyb.X5, null, this);
        setPadding(0, bm.M(5.0f), 0, bm.M(5.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(bm.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, gyb.h0);
        }
    }

    @Override
    public final void updateColors() {
        yw3 yw3Var = this.a;
        try {
            yw3Var.setHintColor(gyb.v0(null, gyb.Ge, false));
            yw3Var.setCursorColor(gyb.v0(null, gyb.He, false));
            yw3Var.setHandlesColor(gyb.v0(null, gyb.gg, false));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
