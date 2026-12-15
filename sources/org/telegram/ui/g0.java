package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class g0 extends fg9 {
    public final Context c;
    public fyb d;
    public ArrayList e;
    public final ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override
    public final boolean D(hh9 hh9Var) {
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
        fyb A0;
        if (this.f.f == 1) {
            A0 = gyb.J;
        } else {
            A0 = gyb.A0();
        }
        this.d = A0;
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        View view = hh9Var.a;
        int d = d(i);
        if (d != 0) {
            if (d != 1) {
                return;
            }
            syb sybVar = (syb) view;
            fyb fybVar = this.d;
            int i2 = syb.c;
            sybVar.getClass();
            if (fybVar.X >= 8) {
                sybVar.b = new int[]{fybVar.j(6), fybVar.j(4), fybVar.j(7), fybVar.j(2), fybVar.j(0), fybVar.j(5), fybVar.j(3)};
                return;
            } else {
                sybVar.b = new int[7];
                return;
            }
        }
        ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
        innerAccentView.d = this.d;
        innerAccentView.e = (eyb) this.e.get(i);
        innerAccentView.a(false);
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            return new hh9(new syb(context));
        }
        return new hh9(new ThemeActivity.InnerAccentView(context));
    }
}
