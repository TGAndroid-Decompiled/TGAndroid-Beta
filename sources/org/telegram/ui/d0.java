package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class d0 extends bh9 {
    public final Context c;
    public xle d;
    public ArrayList e;
    public final ThemeActivity f;

    public d0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override
    public final boolean D(ci9 ci9Var) {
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
        xle B0;
        if (this.f.f == 1) {
            B0 = yle.J;
        } else {
            B0 = yle.B0();
        }
        this.d = B0;
        this.e = new ArrayList(this.d.f0);
        super.f();
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        View view = ci9Var.a;
        int d = d(i);
        if (d != 0) {
            if (d != 1) {
                return;
            }
            kme kmeVar = (kme) view;
            xle xleVar = this.d;
            int i2 = kme.c;
            kmeVar.getClass();
            if (xleVar.a0 >= 8) {
                kmeVar.b = new int[]{xleVar.j(6), xleVar.j(4), xleVar.j(7), xleVar.j(2), xleVar.j(0), xleVar.j(5), xleVar.j(3)};
                return;
            } else {
                kmeVar.b = new int[7];
                return;
            }
        }
        ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
        innerAccentView.d = this.d;
        innerAccentView.e = (wle) this.e.get(i);
        innerAccentView.a(false);
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            return new ci9(new kme(context));
        }
        return new ci9(new ThemeActivity.InnerAccentView(context));
    }
}
