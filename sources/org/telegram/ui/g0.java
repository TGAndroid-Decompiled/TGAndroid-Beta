package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class g0 extends zf9 {
    public final Context c;
    public uxb d;
    public ArrayList e;
    public final ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override
    public final boolean D(bh9 bh9Var) {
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
        uxb A0;
        if (this.f.f == 1) {
            A0 = vxb.J;
        } else {
            A0 = vxb.A0();
        }
        this.d = A0;
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        View view = bh9Var.a;
        int d = d(i);
        if (d != 0) {
            if (d != 1) {
                return;
            }
            hyb hybVar = (hyb) view;
            uxb uxbVar = this.d;
            int i2 = hyb.c;
            hybVar.getClass();
            if (uxbVar.X >= 8) {
                hybVar.b = new int[]{uxbVar.j(6), uxbVar.j(4), uxbVar.j(7), uxbVar.j(2), uxbVar.j(0), uxbVar.j(5), uxbVar.j(3)};
                return;
            } else {
                hybVar.b = new int[7];
                return;
            }
        }
        ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
        innerAccentView.d = this.d;
        innerAccentView.e = (txb) this.e.get(i);
        innerAccentView.a(false);
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            return new bh9(new hyb(context));
        }
        return new bh9(new ThemeActivity.InnerAccentView(context));
    }
}
