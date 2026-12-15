package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class y82 extends fg9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final a92 f;

    public y82(a92 a92Var, Context context) {
        this.f = a92Var;
        this.c = context;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        if (hh9Var.f == 0) {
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
    public final void t(defpackage.hh9 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y82.t(hh9, int):void");
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        View ba9Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                ba9Var = new View(context);
                ba9Var.setTag(-33024);
            } else {
                ba9Var = new View(context);
                ba9Var.setLayoutParams(new tg9(-1, bm.M(56.0f)));
                ba9Var.setTag(-33024);
            }
        } else {
            ba9Var = new ba9(this.f.c, context, false);
        }
        return new hh9(ba9Var);
    }
}
