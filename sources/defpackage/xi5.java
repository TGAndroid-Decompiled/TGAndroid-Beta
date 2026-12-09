package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class xi5 extends LinearLayout implements fwb {
    public final jw3 a;
    public boolean b;
    public int c;
    public ui5 d;
    public String e;
    public final wi5 f;
    public final aj5 h;

    public xi5(aj5 aj5Var, Context context) {
        super(context);
        this.h = aj5Var;
        this.f = new wi5(this);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        lxb.X(textView, nwb.j5, null);
        textView.setText("t.me/addemoji/");
        jw3 jw3Var = new jw3(context, null);
        this.a = jw3Var;
        jw3Var.setLines(1);
        jw3Var.setSingleLine(true);
        jw3Var.setInputType(16384);
        jw3Var.setTextSize(1, 16.0f);
        lxb.X(jw3Var, nwb.Le, null);
        lxb.G(jw3Var, nwb.Yc, null);
        lxb.C(jw3Var, nwb.lg, null);
        int i = nwb.Me;
        lxb.l(jw3Var, 34, i, null);
        lxb.D(jw3Var, i, null);
        lxb.l(jw3Var, 30, nwb.Ne, null);
        lxb.l(jw3Var, 36, nwb.mg, null);
        jw3Var.setBackground(null);
        jw3Var.setHint(kh6.M0(2131754426, null));
        addView(textView, k1f.t(-2, -2, 16, 20, 0, 0, 0));
        addView(jw3Var, k1f.t(-1, -2, 16, -4, 0, 0, 0));
        lxb.h(nwb.d6, null, this);
        setPadding(0, bm.M(5.0f), 0, bm.M(5.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(bm.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, nwb.j0);
        }
    }

    @Override
    public final void updateColors() {
        jw3 jw3Var = this.a;
        try {
            jw3Var.setHintColor(nwb.x0(null, nwb.Me, false));
            jw3Var.setCursorColor(nwb.x0(null, nwb.Ne, false));
            jw3Var.setHandlesColor(nwb.x0(null, nwb.mg, false));
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
