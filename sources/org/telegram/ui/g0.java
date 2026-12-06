package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class g0 extends be9 {
    public final Context c;
    public rvb d;
    public ArrayList e;
    public final ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override
    public final boolean D(ef9 ef9Var) {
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
        rvb C0;
        if (this.f.f == 1) {
            C0 = svb.J;
        } else {
            C0 = svb.C0();
        }
        this.d = C0;
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        View view = ef9Var.a;
        int d = d(i);
        if (d != 0) {
            if (d != 1) {
                return;
            }
            ewb ewbVar = (ewb) view;
            rvb rvbVar = this.d;
            int i2 = ewb.c;
            ewbVar.getClass();
            if (rvbVar.X >= 8) {
                ewbVar.b = new int[]{rvbVar.j(6), rvbVar.j(4), rvbVar.j(7), rvbVar.j(2), rvbVar.j(0), rvbVar.j(5), rvbVar.j(3)};
                return;
            } else {
                ewbVar.b = new int[7];
                return;
            }
        }
        ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
        innerAccentView.d = this.d;
        innerAccentView.e = (qvb) this.e.get(i);
        innerAccentView.a(false);
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            return new ef9(new ewb(context));
        }
        return new ef9(new ThemeActivity.InnerAccentView(context));
    }
}
