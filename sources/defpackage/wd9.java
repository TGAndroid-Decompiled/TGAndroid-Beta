package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class wd9 extends c3f {
    public static final int b = 0;

    static {
        c3f.h(new c3f());
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        dc7 dc7Var = (dc7) view;
        dc7Var.a((TLObject) d3fVar.H, d3fVar.A, true);
        dc7Var.setOnClickListener(d3fVar.E);
    }

    @Override
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        if (d3fVar.C == d3fVar2.C) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        dc7 dc7Var = new dc7(context);
        dc7Var.setBackground(aje.L0(false));
        return dc7Var;
    }

    @Override
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        if (d3fVar.C == d3fVar2.C) {
            return true;
        }
        return false;
    }
}
