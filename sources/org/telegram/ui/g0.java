package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class g0 extends k99 {
    public final Context c;
    public oqb d;
    public ArrayList e;
    public final ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override
    public final boolean D(na9 na9Var) {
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
        oqb B0;
        if (this.f.f == 1) {
            B0 = pqb.J;
        } else {
            B0 = pqb.B0();
        }
        this.d = B0;
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override
    public final void t(na9 na9Var, int i) {
        View view = na9Var.a;
        int d = d(i);
        if (d != 0) {
            if (d != 1) {
                return;
            }
            brb brbVar = (brb) view;
            oqb oqbVar = this.d;
            int i2 = brb.c;
            brbVar.getClass();
            if (oqbVar.X >= 8) {
                brbVar.b = new int[]{oqbVar.j(6), oqbVar.j(4), oqbVar.j(7), oqbVar.j(2), oqbVar.j(0), oqbVar.j(5), oqbVar.j(3)};
                return;
            } else {
                brbVar.b = new int[7];
                return;
            }
        }
        ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
        innerAccentView.d = this.d;
        innerAccentView.e = (nqb) this.e.get(i);
        innerAccentView.a(false);
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            return new na9(new brb(context));
        }
        return new na9(new ThemeActivity.InnerAccentView(context));
    }
}
