package defpackage;

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class zh1 extends sb9 {
    public final Activity c;
    public final ysb d;
    public final int e;
    public final bi1 f;

    public zh1(bi1 bi1Var, Activity activity, ysb ysbVar, int i) {
        this.f = bi1Var;
        this.c = activity;
        this.d = ysbVar;
        this.e = i;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return true;
    }

    @Override
    public final int b() {
        wf7 wf7Var = fg7.s1(this.e).F3;
        if (wf7Var == null) {
            return 0;
        }
        return wf7Var.c.size();
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        boolean z;
        ai1 ai1Var = (ai1) yc9Var.a;
        aub.h(ctb.d6, this.d, ai1Var);
        if (i == this.f.e) {
            z = true;
        } else {
            z = false;
        }
        ai1Var.s = z;
        ai1Var.w.f(z, true);
        ai1Var.invalidate();
        wf7 wf7Var = fg7.s1(this.e).F3;
        if (wf7Var != null) {
            ArrayList arrayList = wf7Var.c;
            if (i >= 0 && i < arrayList.size()) {
                ai1Var.a((vf7) arrayList.get(i));
            }
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        return new yc9(new ai1(this.f, this.c));
    }
}
