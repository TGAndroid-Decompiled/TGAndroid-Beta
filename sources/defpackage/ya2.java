package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ya2 extends to9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final ab2 f;

    public ya2(ab2 ab2Var, Context context) {
        this.f = ab2Var;
        this.c = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        if (vp9Var.f == 0) {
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
    public final void t(defpackage.vp9 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ya2.t(vp9, int):void");
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View qi9Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                qi9Var = new View(context);
                qi9Var.setTag(-33024);
            } else {
                qi9Var = new View(context);
                qi9Var.setLayoutParams(new hp9(-1, cn.M(56.0f)));
                qi9Var.setTag(-33024);
            }
        } else {
            qi9Var = new qi9(this.f.c, context, false);
        }
        return new vp9(qi9Var);
    }
}
