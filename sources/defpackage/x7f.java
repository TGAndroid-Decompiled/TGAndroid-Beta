package defpackage;

import android.content.Context;
import android.view.View;
public final class x7f extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        boolean z2;
        y7f y7fVar = (y7f) view;
        boolean z3 = false;
        if (affVar.s) {
            y7fVar.e();
        } else {
            Object obj = affVar.H;
            if (obj == null) {
                if (affVar.C == -2) {
                    y7fVar.b(affVar.r, affVar.e);
                } else {
                    if ((affVar.z & 1) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    y7fVar.c(z2, affVar.r, affVar.e);
                }
            } else if (obj instanceof fyb) {
                if (!affVar.J) {
                    y7fVar.f((fyb) obj, affVar.e);
                } else {
                    y7fVar.a(affVar.y, (fyb) obj, affVar.e);
                }
            }
        }
        if (pgfVar != null && pgfVar.n3 && y7fVar.I) {
            z3 = true;
        }
        y7fVar.setReorder(z3);
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        return new y7f(i, wueVar, context);
    }
}
