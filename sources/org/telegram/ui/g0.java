package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class g0 extends qa9 {
    public final Context c;
    public wrb d;
    public ArrayList e;
    public final ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    @Override
    public final int b() {
        if (this.e.isEmpty()) {
            return 0;
        }
        return this.e.size() + 1;
    }

    @Override
    public final int d(int i) {
        if (i == b() - 1) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void f() {
        wrb B0;
        if (this.f.f == 1) {
            B0 = xrb.J;
        } else {
            B0 = xrb.B0();
        }
        this.d = B0;
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        View view = ub9Var.a;
        int d = d(i);
        if (d != 0) {
            if (d != 1) {
                return;
            }
            jsb jsbVar = (jsb) view;
            wrb wrbVar = this.d;
            int i2 = jsb.c;
            jsbVar.getClass();
            if (wrbVar.X >= 8) {
                jsbVar.b = new int[]{wrbVar.j(6), wrbVar.j(4), wrbVar.j(7), wrbVar.j(2), wrbVar.j(0), wrbVar.j(5), wrbVar.j(3)};
                return;
            } else {
                jsbVar.b = new int[7];
                return;
            }
        }
        ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
        innerAccentView.d = this.d;
        innerAccentView.e = (vrb) this.e.get(i);
        innerAccentView.a(false);
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            return new ub9(new jsb(context));
        }
        return new ub9(new ThemeActivity.InnerAccentView(context));
    }
}
