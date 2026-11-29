package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class g0 extends t99 {
    public final Context c;
    public arb d;
    public ArrayList e;
    public final ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override
    public final boolean D(xa9 xa9Var) {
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
        arb B0;
        if (this.f.f == 1) {
            B0 = brb.J;
        } else {
            B0 = brb.B0();
        }
        this.d = B0;
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        View view = xa9Var.a;
        int d = d(i);
        if (d != 0) {
            if (d != 1) {
                return;
            }
            orb orbVar = (orb) view;
            arb arbVar = this.d;
            int i2 = orb.c;
            orbVar.getClass();
            if (arbVar.X >= 8) {
                orbVar.b = new int[]{arbVar.j(6), arbVar.j(4), arbVar.j(7), arbVar.j(2), arbVar.j(0), arbVar.j(5), arbVar.j(3)};
                return;
            } else {
                orbVar.b = new int[7];
                return;
            }
        }
        ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
        innerAccentView.d = this.d;
        innerAccentView.e = (zqb) this.e.get(i);
        innerAccentView.a(false);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            return new xa9(new orb(context));
        }
        return new xa9(new ThemeActivity.InnerAccentView(context));
    }
}
