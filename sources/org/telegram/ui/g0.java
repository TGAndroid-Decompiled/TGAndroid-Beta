package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class g0 extends an9 {
    public final Context c;
    public i6c d;
    public ArrayList e;
    public final ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override
    public final boolean D(co9 co9Var) {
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
        i6c A0;
        if (this.f.f == 1) {
            A0 = j6c.J;
        } else {
            A0 = j6c.A0();
        }
        this.d = A0;
        this.e = new ArrayList(this.d.f0);
        super.f();
    }

    @Override
    public final void t(co9 co9Var, int i) {
        View view = co9Var.a;
        int d = d(i);
        if (d != 0) {
            if (d != 1) {
                return;
            }
            w6c w6cVar = (w6c) view;
            i6c i6cVar = this.d;
            int i2 = w6c.c;
            w6cVar.getClass();
            if (i6cVar.a0 >= 8) {
                w6cVar.b = new int[]{i6cVar.j(6), i6cVar.j(4), i6cVar.j(7), i6cVar.j(2), i6cVar.j(0), i6cVar.j(5), i6cVar.j(3)};
                return;
            } else {
                w6cVar.b = new int[7];
                return;
            }
        }
        ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
        innerAccentView.d = this.d;
        innerAccentView.e = (h6c) this.e.get(i);
        innerAccentView.a(false);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            return new co9(new w6c(context));
        }
        return new co9(new ThemeActivity.InnerAccentView(context));
    }
}
