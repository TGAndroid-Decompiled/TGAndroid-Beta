package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class g0 extends pb9 {
    public final Context c;
    public ysb d;
    public ArrayList e;
    public final ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override
    public final boolean D(vc9 vc9Var) {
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
        ysb B0;
        if (this.f.f == 1) {
            B0 = zsb.J;
        } else {
            B0 = zsb.B0();
        }
        this.d = B0;
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        View view = vc9Var.a;
        int d = d(i);
        if (d != 0) {
            if (d != 1) {
                return;
            }
            ltb ltbVar = (ltb) view;
            ysb ysbVar = this.d;
            int i2 = ltb.c;
            ltbVar.getClass();
            if (ysbVar.X >= 8) {
                ltbVar.b = new int[]{ysbVar.j(6), ysbVar.j(4), ysbVar.j(7), ysbVar.j(2), ysbVar.j(0), ysbVar.j(5), ysbVar.j(3)};
                return;
            } else {
                ltbVar.b = new int[7];
                return;
            }
        }
        ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
        innerAccentView.d = this.d;
        innerAccentView.e = (xsb) this.e.get(i);
        innerAccentView.a(false);
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            return new vc9(new ltb(context));
        }
        return new vc9(new ThemeActivity.InnerAccentView(context));
    }
}
