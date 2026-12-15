package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class g0 extends dg9 {
    public final Context c;
    public dyb d;
    public ArrayList e;
    public final ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override
    public final boolean D(fh9 fh9Var) {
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
        dyb A0;
        if (this.f.f == 1) {
            A0 = eyb.J;
        } else {
            A0 = eyb.A0();
        }
        this.d = A0;
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        View view = fh9Var.a;
        int d = d(i);
        if (d != 0) {
            if (d != 1) {
                return;
            }
            qyb qybVar = (qyb) view;
            dyb dybVar = this.d;
            int i2 = qyb.c;
            qybVar.getClass();
            if (dybVar.X >= 8) {
                qybVar.b = new int[]{dybVar.j(6), dybVar.j(4), dybVar.j(7), dybVar.j(2), dybVar.j(0), dybVar.j(5), dybVar.j(3)};
                return;
            } else {
                qybVar.b = new int[7];
                return;
            }
        }
        ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
        innerAccentView.d = this.d;
        innerAccentView.e = (cyb) this.e.get(i);
        innerAccentView.a(false);
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            return new fh9(new qyb(context));
        }
        return new fh9(new ThemeActivity.InnerAccentView(context));
    }
}
