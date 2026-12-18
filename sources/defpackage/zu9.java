package defpackage;

import android.content.Context;
import android.view.View;
public final class zu9 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        av9 av9Var = (av9) view;
        mm0 mm0Var = (mm0) zqcVar.H;
        av9Var.a = mm0Var;
        av9Var.I = (yu9) zqcVar.I;
        av9Var.c(mm0Var);
        av9Var.h();
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        av9 av9Var = new av9(i, f6cVar, context);
        av9Var.setBackground(new qw9(j6c.u0(j6c.X5, f6cVar)));
        return av9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
