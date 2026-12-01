package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class g0 extends tb9 {
    public final Context c;
    public dtb d;
    public ArrayList e;
    public final ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override
    public final boolean D(zc9 zc9Var) {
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
        dtb B0;
        if (this.f.f == 1) {
            B0 = etb.J;
        } else {
            B0 = etb.B0();
        }
        this.d = B0;
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        View view = zc9Var.a;
        int d = d(i);
        if (d != 0) {
            if (d != 1) {
                return;
            }
            qtb qtbVar = (qtb) view;
            dtb dtbVar = this.d;
            int i2 = qtb.c;
            qtbVar.getClass();
            if (dtbVar.X >= 8) {
                qtbVar.b = new int[]{dtbVar.j(6), dtbVar.j(4), dtbVar.j(7), dtbVar.j(2), dtbVar.j(0), dtbVar.j(5), dtbVar.j(3)};
                return;
            } else {
                qtbVar.b = new int[7];
                return;
            }
        }
        ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
        innerAccentView.d = this.d;
        innerAccentView.e = (ctb) this.e.get(i);
        innerAccentView.a(false);
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            return new zc9(new qtb(context));
        }
        return new zc9(new ThemeActivity.InnerAccentView(context));
    }
}
