package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class g0 extends lc9 {
    public final Context c;
    public wtb d;
    public ArrayList e;
    public final ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override
    public final boolean D(pd9 pd9Var) {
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
        wtb B0;
        if (this.f.f == 1) {
            B0 = xtb.J;
        } else {
            B0 = xtb.B0();
        }
        this.d = B0;
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        View view = pd9Var.a;
        int d = d(i);
        if (d != 0) {
            if (d != 1) {
                return;
            }
            jub jubVar = (jub) view;
            wtb wtbVar = this.d;
            int i2 = jub.c;
            jubVar.getClass();
            if (wtbVar.X >= 8) {
                jubVar.b = new int[]{wtbVar.j(6), wtbVar.j(4), wtbVar.j(7), wtbVar.j(2), wtbVar.j(0), wtbVar.j(5), wtbVar.j(3)};
                return;
            } else {
                jubVar.b = new int[7];
                return;
            }
        }
        ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
        innerAccentView.d = this.d;
        innerAccentView.e = (vtb) this.e.get(i);
        innerAccentView.a(false);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            return new pd9(new jub(context));
        }
        return new pd9(new ThemeActivity.InnerAccentView(context));
    }
}
