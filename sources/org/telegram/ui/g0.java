package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class g0 extends tn9 {
    public final Context c;
    public c7c d;
    public ArrayList e;
    public final ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override
    public final boolean D(vo9 vo9Var) {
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
        c7c B0;
        if (this.f.f == 1) {
            B0 = d7c.J;
        } else {
            B0 = d7c.B0();
        }
        this.d = B0;
        this.e = new ArrayList(this.d.f0);
        super.f();
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        View view = vo9Var.a;
        int d = d(i);
        if (d != 0) {
            if (d != 1) {
                return;
            }
            p7c p7cVar = (p7c) view;
            c7c c7cVar = this.d;
            int i2 = p7c.c;
            p7cVar.getClass();
            if (c7cVar.a0 >= 8) {
                p7cVar.b = new int[]{c7cVar.j(6), c7cVar.j(4), c7cVar.j(7), c7cVar.j(2), c7cVar.j(0), c7cVar.j(5), c7cVar.j(3)};
                return;
            } else {
                p7cVar.b = new int[7];
                return;
            }
        }
        ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
        innerAccentView.d = this.d;
        innerAccentView.e = (b7c) this.e.get(i);
        innerAccentView.a(false);
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            return new vo9(new p7c(context));
        }
        return new vo9(new ThemeActivity.InnerAccentView(context));
    }
}
