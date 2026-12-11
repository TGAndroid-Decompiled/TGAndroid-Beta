package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class wi5 extends LinearLayout implements bwb {
    public final hw3 a;
    public boolean b;
    public int c;
    public ti5 d;
    public String e;
    public final vi5 f;
    public final zi5 h;

    public wi5(zi5 zi5Var, Context context) {
        super(context);
        this.h = zi5Var;
        this.f = new vi5(this);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        hxb.X(textView, jwb.j5, null);
        textView.setText("t.me/addemoji/");
        hw3 hw3Var = new hw3(context, null);
        this.a = hw3Var;
        hw3Var.setLines(1);
        hw3Var.setSingleLine(true);
        hw3Var.setInputType(16384);
        hw3Var.setTextSize(1, 16.0f);
        hxb.X(hw3Var, jwb.Le, null);
        hxb.G(hw3Var, jwb.Yc, null);
        hxb.C(hw3Var, jwb.lg, null);
        int i = jwb.Me;
        hxb.l(hw3Var, 34, i, null);
        hxb.D(hw3Var, i, null);
        hxb.l(hw3Var, 30, jwb.Ne, null);
        hxb.l(hw3Var, 36, jwb.mg, null);
        hw3Var.setBackground(null);
        hw3Var.setHint(jh6.M0(2131754426, null));
        addView(textView, b1f.t(-2, -2, 16, 20, 0, 0, 0));
        addView(hw3Var, b1f.t(-1, -2, 16, -4, 0, 0, 0));
        hxb.h(jwb.d6, null, this);
        setPadding(0, am.M(5.0f), 0, am.M(5.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(am.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, jwb.j0);
        }
    }

    @Override
    public final void updateColors() {
        hw3 hw3Var = this.a;
        try {
            hw3Var.setHintColor(jwb.x0(null, jwb.Me, false));
            hw3Var.setCursorColor(jwb.x0(null, jwb.Ne, false));
            hw3Var.setHandlesColor(jwb.x0(null, jwb.mg, false));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
