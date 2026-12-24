package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class g0 extends ai9 {
    public final Context c;
    public o0c d;
    public ArrayList e;
    public final ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override
    public final boolean D(cj9 cj9Var) {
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
        o0c B0;
        if (this.f.f == 1) {
            B0 = p0c.J;
        } else {
            B0 = p0c.B0();
        }
        this.d = B0;
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        View view = cj9Var.a;
        int d = d(i);
        if (d != 0) {
            if (d != 1) {
                return;
            }
            b1c b1cVar = (b1c) view;
            o0c o0cVar = this.d;
            int i2 = b1c.c;
            b1cVar.getClass();
            if (o0cVar.X >= 8) {
                b1cVar.b = new int[]{o0cVar.j(6), o0cVar.j(4), o0cVar.j(7), o0cVar.j(2), o0cVar.j(0), o0cVar.j(5), o0cVar.j(3)};
                return;
            } else {
                b1cVar.b = new int[7];
                return;
            }
        }
        ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
        innerAccentView.d = this.d;
        innerAccentView.e = (n0c) this.e.get(i);
        innerAccentView.a(false);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            return new cj9(new b1c(context));
        }
        return new cj9(new ThemeActivity.InnerAccentView(context));
    }
}
