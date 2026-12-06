package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class w82 extends be9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final y82 f;

    public w82(y82 y82Var, Context context) {
        this.f = y82Var;
        this.c = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f == 0) {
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
    public final void t(defpackage.ef9 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w82.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View y79Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                y79Var = new View(context);
                y79Var.setTag(-33024);
            } else {
                y79Var = new View(context);
                y79Var.setLayoutParams(new qe9(-1, ul.M(56.0f)));
                y79Var.setTag(-33024);
            }
        } else {
            y79Var = new y79(this.f.c, context, false);
        }
        return new ef9(y79Var);
    }
}
