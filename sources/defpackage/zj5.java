package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class zj5 extends LinearLayout implements tie {
    public final nx3 a;
    public boolean b;
    public int c;
    public va5 d;
    public String e;
    public final yj5 f;
    public final ck5 h;

    public zj5(ck5 ck5Var, Context context) {
        super(context);
        this.h = ck5Var;
        this.f = new yj5(this);
        TextView k = g59.k(context, 1, 16.0f);
        cke.X(k, aje.d5, null);
        k.setText("t.me/addemoji/");
        nx3 nx3Var = new nx3(context, null);
        this.a = nx3Var;
        nx3Var.setLines(1);
        nx3Var.setSingleLine(true);
        nx3Var.setInputType(16384);
        nx3Var.setTextSize(1, 16.0f);
        cke.X(nx3Var, aje.Fe, null);
        cke.G(nx3Var, aje.Sc, null);
        cke.C(nx3Var, aje.fg, null);
        int i = aje.Ge;
        cke.l(nx3Var, 34, i, null);
        cke.D(nx3Var, i, null);
        cke.l(nx3Var, 30, aje.He, null);
        cke.l(nx3Var, 36, aje.gg, null);
        nx3Var.setBackground(null);
        nx3Var.setHint(ki6.M0(2131754426, null));
        addView(k, nqh.t(-2, -2, 16, 20, 0, 0, 0));
        addView(nx3Var, nqh.t(-1, -2, 16, -4, 0, 0, 0));
        cke.h(aje.X5, null, this);
        setPadding(0, nm.M(5.0f), 0, nm.M(5.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(nm.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, aje.h0);
        }
    }

    @Override
    public final void updateColors() {
        nx3 nx3Var = this.a;
        try {
            nx3Var.setHintColor(aje.v0(null, aje.Ge, false));
            nx3Var.setCursorColor(aje.v0(null, aje.He, false));
            nx3Var.setHandlesColor(aje.v0(null, aje.gg, false));
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
