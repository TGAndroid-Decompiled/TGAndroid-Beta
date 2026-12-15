package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class y82 extends cg9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final a92 f;

    public y82(a92 a92Var, Context context) {
        this.f = a92Var;
        this.c = context;
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        if (eh9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.size() + 2;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == b() - 1) {
            return 2;
        }
        return 0;
    }

    @Override
    public final void f() {
        super.f();
        this.f.e0();
    }

    @Override
    public final void t(defpackage.eh9 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y82.t(eh9, int):void");
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View y99Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                y99Var = new View(context);
                y99Var.setTag(-33024);
            } else {
                y99Var = new View(context);
                y99Var.setLayoutParams(new qg9(-1, bm.M(56.0f)));
                y99Var.setTag(-33024);
            }
        } else {
            y99Var = new y99(this.f.c, context, false);
        }
        return new eh9(y99Var);
    }
}
