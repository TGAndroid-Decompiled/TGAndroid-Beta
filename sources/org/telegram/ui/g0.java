package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class g0 extends kc9 {
    public final Context c;
    public vtb d;
    public ArrayList e;
    public final ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override
    public final boolean D(od9 od9Var) {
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
        vtb B0;
        if (this.f.f == 1) {
            B0 = wtb.J;
        } else {
            B0 = wtb.B0();
        }
        this.d = B0;
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override
    public final void t(od9 od9Var, int i) {
        View view = od9Var.a;
        int d = d(i);
        if (d != 0) {
            if (d != 1) {
                return;
            }
            iub iubVar = (iub) view;
            vtb vtbVar = this.d;
            int i2 = iub.c;
            iubVar.getClass();
            if (vtbVar.X >= 8) {
                iubVar.b = new int[]{vtbVar.j(6), vtbVar.j(4), vtbVar.j(7), vtbVar.j(2), vtbVar.j(0), vtbVar.j(5), vtbVar.j(3)};
                return;
            } else {
                iubVar.b = new int[7];
                return;
            }
        }
        ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
        innerAccentView.d = this.d;
        innerAccentView.e = (utb) this.e.get(i);
        innerAccentView.a(false);
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            return new od9(new iub(context));
        }
        return new od9(new ThemeActivity.InnerAccentView(context));
    }
}
