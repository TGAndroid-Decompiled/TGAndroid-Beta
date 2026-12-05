package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class g0 extends sd9 {
    public final Context c;
    public kvb d;
    public ArrayList e;
    public final ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override
    public final boolean D(ue9 ue9Var) {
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
        kvb B0;
        if (this.f.f == 1) {
            B0 = lvb.J;
        } else {
            B0 = lvb.B0();
        }
        this.d = B0;
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        View view = ue9Var.a;
        int d = d(i);
        if (d != 0) {
            if (d != 1) {
                return;
            }
            xvb xvbVar = (xvb) view;
            kvb kvbVar = this.d;
            int i2 = xvb.c;
            xvbVar.getClass();
            if (kvbVar.X >= 8) {
                xvbVar.b = new int[]{kvbVar.j(6), kvbVar.j(4), kvbVar.j(7), kvbVar.j(2), kvbVar.j(0), kvbVar.j(5), kvbVar.j(3)};
                return;
            } else {
                xvbVar.b = new int[7];
                return;
            }
        }
        ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
        innerAccentView.d = this.d;
        innerAccentView.e = (jvb) this.e.get(i);
        innerAccentView.a(false);
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            return new ue9(new xvb(context));
        }
        return new ue9(new ThemeActivity.InnerAccentView(context));
    }
}
