package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class g0 extends cg9 {
    public final Context c;
    public byb d;
    public ArrayList e;
    public final ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override
    public final boolean D(eh9 eh9Var) {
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
        byb A0;
        if (this.f.f == 1) {
            A0 = cyb.J;
        } else {
            A0 = cyb.A0();
        }
        this.d = A0;
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        View view = eh9Var.a;
        int d = d(i);
        if (d != 0) {
            if (d != 1) {
                return;
            }
            oyb oybVar = (oyb) view;
            byb bybVar = this.d;
            int i2 = oyb.c;
            oybVar.getClass();
            if (bybVar.X >= 8) {
                oybVar.b = new int[]{bybVar.j(6), bybVar.j(4), bybVar.j(7), bybVar.j(2), bybVar.j(0), bybVar.j(5), bybVar.j(3)};
                return;
            } else {
                oybVar.b = new int[7];
                return;
            }
        }
        ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
        innerAccentView.d = this.d;
        innerAccentView.e = (ayb) this.e.get(i);
        innerAccentView.a(false);
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            return new eh9(new oyb(context));
        }
        return new eh9(new ThemeActivity.InnerAccentView(context));
    }
}
