package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class g0 extends to9 {
    public final Context c;
    public k8c d;
    public ArrayList e;
    public final ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override
    public final boolean D(vp9 vp9Var) {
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
        k8c B0;
        if (this.f.f == 1) {
            B0 = l8c.J;
        } else {
            B0 = l8c.B0();
        }
        this.d = B0;
        this.e = new ArrayList(this.d.f0);
        super.f();
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        View view = vp9Var.a;
        int d = d(i);
        if (d != 0) {
            if (d != 1) {
                return;
            }
            x8c x8cVar = (x8c) view;
            k8c k8cVar = this.d;
            int i2 = x8c.c;
            x8cVar.getClass();
            if (k8cVar.a0 >= 8) {
                x8cVar.b = new int[]{k8cVar.j(6), k8cVar.j(4), k8cVar.j(7), k8cVar.j(2), k8cVar.j(0), k8cVar.j(5), k8cVar.j(3)};
                return;
            } else {
                x8cVar.b = new int[7];
                return;
            }
        }
        ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
        innerAccentView.d = this.d;
        innerAccentView.e = (j8c) this.e.get(i);
        innerAccentView.a(false);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            return new vp9(new x8c(context));
        }
        return new vp9(new ThemeActivity.InnerAccentView(context));
    }
}
