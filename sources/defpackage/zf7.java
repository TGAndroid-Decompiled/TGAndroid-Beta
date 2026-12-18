package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class zf7 extends an9 {
    public final Context c;
    public final tn0 d;
    public final f20 e;
    public final boolean f;
    public final zb8 h;

    public zf7(zb8 zb8Var, Context context, tn0 tn0Var, f20 f20Var, boolean z) {
        this.h = zb8Var;
        this.c = context;
        this.d = tn0Var;
        this.e = f20Var;
        this.f = z;
    }

    @Override
    public final boolean D(co9 co9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.h.x0.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.h.x0;
        return ed2.c((ug7) arrayList.get((arrayList.size() - 1) - i)).ordinal();
    }

    @Override
    public final void t(co9 co9Var, int i) {
        boolean z;
        boolean z2;
        mg7 d;
        boolean z3;
        zb8 zb8Var = this.h;
        ArrayList arrayList = zb8Var.x0;
        ug7 ug7Var = (ug7) arrayList.get((arrayList.size() - 1) - i);
        View view = co9Var.a;
        if (view instanceof bf2) {
            bf2 bf2Var = (bf2) view;
            pg7 pg7Var = zb8Var.y0;
            if (pg7Var != null && (d = pg7Var.d(ug7Var)) != null) {
                if (d.c != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z = z3;
            } else {
                z = false;
            }
            pg7 pg7Var2 = zb8Var.y0;
            if (pg7Var2 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            bf2Var.D3(ug7Var, pg7Var2, z2, z, false, false);
        } else if (view instanceof hn1) {
            ((hn1) view).setMessageObject(ug7Var);
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        bg7 bg7Var = this.h.I0;
        ed2 ed2Var = ed2.P[i];
        boolean b = ed2Var.b();
        Context context = this.c;
        if (b) {
            hn1 A = hn1.A(context, ed2Var, false, bg7Var);
            xn0 xn0Var = new xn0(this.d, A, 10, false);
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTypeface(cm.o());
            textPaint.setTextSize(cm.M(Math.max(16, hwa.S0) - 2));
            textPaint.setColor(-1);
            A.setPaintsOverride(new re3(this, textPaint, xn0Var));
            return new co9(A);
        }
        yf7 yf7Var = new yf7(this, context, ztc.w0, bg7Var);
        yf7Var.l6 = true;
        return new co9(yf7Var);
    }
}
