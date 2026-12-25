package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class wa2 extends tn9 {
    public final Context c;
    public final ArrayList d = new ArrayList();
    public String e;
    public final ya2 f;

    public wa2(ya2 ya2Var, Context context) {
        this.f = ya2Var;
        this.c = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f == 0) {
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
    public final void t(defpackage.vo9 r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa2.t(vo9, int):void");
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View qh9Var;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                qh9Var = new View(context);
                qh9Var.setTag(-33024);
            } else {
                qh9Var = new View(context);
                qh9Var.setLayoutParams(new ho9(-1, cn.M(56.0f)));
                qh9Var.setTag(-33024);
            }
        } else {
            qh9Var = new qh9(this.f.c, context, false);
        }
        return new vo9(qh9Var);
    }
}
