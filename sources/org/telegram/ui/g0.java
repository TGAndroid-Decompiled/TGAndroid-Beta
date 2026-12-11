package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class g0 extends xe9 {
    public final Context c;
    public iwb d;
    public ArrayList e;
    public final ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override
    public final boolean D(zf9 zf9Var) {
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
        iwb C0;
        if (this.f.f == 1) {
            C0 = jwb.J;
        } else {
            C0 = jwb.C0();
        }
        this.d = C0;
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        View view = zf9Var.a;
        int d = d(i);
        if (d != 0) {
            if (d != 1) {
                return;
            }
            vwb vwbVar = (vwb) view;
            iwb iwbVar = this.d;
            int i2 = vwb.c;
            vwbVar.getClass();
            if (iwbVar.X >= 8) {
                vwbVar.b = new int[]{iwbVar.j(6), iwbVar.j(4), iwbVar.j(7), iwbVar.j(2), iwbVar.j(0), iwbVar.j(5), iwbVar.j(3)};
                return;
            } else {
                vwbVar.b = new int[7];
                return;
            }
        }
        ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
        innerAccentView.d = this.d;
        innerAccentView.e = (hwb) this.e.get(i);
        innerAccentView.a(false);
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            return new zf9(new vwb(context));
        }
        return new zf9(new ThemeActivity.InnerAccentView(context));
    }
}
