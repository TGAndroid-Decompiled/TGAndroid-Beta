package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class y82 extends xe9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final a92 f;

    public y82(a92 a92Var, Context context) {
        this.f = a92Var;
        this.c = context;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (zf9Var.f == 0) {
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
        this.f.d0();
    }

    @Override
    public final void t(defpackage.zf9 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y82.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View u89Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                u89Var = new View(context);
                u89Var.setTag(-33024);
            } else {
                u89Var = new View(context);
                u89Var.setLayoutParams(new lf9(-1, am.M(56.0f)));
                u89Var.setTag(-33024);
            }
        } else {
            u89Var = new u89(this.f.c, context, false);
        }
        return new zf9(u89Var);
    }
}
