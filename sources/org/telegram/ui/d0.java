package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class d0 extends qb9 {
    public final Context c;
    public zue d;
    public ArrayList e;
    public final ThemeActivity f;

    public d0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override
    public final boolean D(rc9 rc9Var) {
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
        zue B0;
        if (this.f.f == 1) {
            B0 = ave.J;
        } else {
            B0 = ave.B0();
        }
        this.d = B0;
        this.e = new ArrayList(this.d.f0);
        super.f();
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        View view = rc9Var.a;
        int d = d(i);
        if (d != 0) {
            if (d != 1) {
                return;
            }
            lve lveVar = (lve) view;
            zue zueVar = this.d;
            int i2 = lve.c;
            lveVar.getClass();
            if (zueVar.a0 >= 8) {
                lveVar.b = new int[]{zueVar.j(6), zueVar.j(4), zueVar.j(7), zueVar.j(2), zueVar.j(0), zueVar.j(5), zueVar.j(3)};
                return;
            } else {
                lveVar.b = new int[7];
                return;
            }
        }
        ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
        innerAccentView.d = this.d;
        innerAccentView.e = (yue) this.e.get(i);
        innerAccentView.a(false);
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            return new rc9(new lve(context));
        }
        return new rc9(new ThemeActivity.InnerAccentView(context));
    }
}
