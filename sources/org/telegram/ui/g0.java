package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class g0 extends no9 {
    public final Context c;
    public nrd d;
    public ArrayList e;
    public final ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override
    public final boolean D(pp9 pp9Var) {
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
        nrd B0;
        if (this.f.f == 1) {
            B0 = ord.J;
        } else {
            B0 = ord.B0();
        }
        this.d = B0;
        this.e = new ArrayList(this.d.f0);
        super.f();
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        View view = pp9Var.a;
        int d = d(i);
        if (d != 0) {
            if (d != 1) {
                return;
            }
            asd asdVar = (asd) view;
            nrd nrdVar = this.d;
            int i2 = asd.c;
            asdVar.getClass();
            if (nrdVar.a0 >= 8) {
                asdVar.b = new int[]{nrdVar.j(6), nrdVar.j(4), nrdVar.j(7), nrdVar.j(2), nrdVar.j(0), nrdVar.j(5), nrdVar.j(3)};
                return;
            } else {
                asdVar.b = new int[7];
                return;
            }
        }
        ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
        innerAccentView.d = this.d;
        innerAccentView.e = (mrd) this.e.get(i);
        innerAccentView.a(false);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            return new pp9(new asd(context));
        }
        return new pp9(new ThemeActivity.InnerAccentView(context));
    }
}
