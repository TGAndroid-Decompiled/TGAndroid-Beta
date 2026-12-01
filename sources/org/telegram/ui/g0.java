package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class g0 extends sb9 {
    public final Context c;
    public btb d;
    public ArrayList e;
    public final ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override
    public final boolean D(yc9 yc9Var) {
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
        btb B0;
        if (this.f.f == 1) {
            B0 = ctb.J;
        } else {
            B0 = ctb.B0();
        }
        this.d = B0;
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        View view = yc9Var.a;
        int d = d(i);
        if (d != 0) {
            if (d != 1) {
                return;
            }
            otb otbVar = (otb) view;
            btb btbVar = this.d;
            int i2 = otb.c;
            otbVar.getClass();
            if (btbVar.X >= 8) {
                otbVar.b = new int[]{btbVar.j(6), btbVar.j(4), btbVar.j(7), btbVar.j(2), btbVar.j(0), btbVar.j(5), btbVar.j(3)};
                return;
            } else {
                otbVar.b = new int[7];
                return;
            }
        }
        ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
        innerAccentView.d = this.d;
        innerAccentView.e = (atb) this.e.get(i);
        innerAccentView.a(false);
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            return new yc9(new otb(context));
        }
        return new yc9(new ThemeActivity.InnerAccentView(context));
    }
}
