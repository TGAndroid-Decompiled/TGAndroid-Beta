package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class g0 extends gf9 {
    public final Context c;
    public mwb d;
    public ArrayList e;
    public final ThemeActivity f;

    public g0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override
    public final boolean D(ig9 ig9Var) {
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
        mwb C0;
        if (this.f.f == 1) {
            C0 = nwb.J;
        } else {
            C0 = nwb.C0();
        }
        this.d = C0;
        this.e = new ArrayList(this.d.c0);
        super.f();
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        View view = ig9Var.a;
        int d = d(i);
        if (d != 0) {
            if (d != 1) {
                return;
            }
            zwb zwbVar = (zwb) view;
            mwb mwbVar = this.d;
            int i2 = zwb.c;
            zwbVar.getClass();
            if (mwbVar.X >= 8) {
                zwbVar.b = new int[]{mwbVar.j(6), mwbVar.j(4), mwbVar.j(7), mwbVar.j(2), mwbVar.j(0), mwbVar.j(5), mwbVar.j(3)};
                return;
            } else {
                zwbVar.b = new int[7];
                return;
            }
        }
        ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
        innerAccentView.d = this.d;
        innerAccentView.e = (lwb) this.e.get(i);
        innerAccentView.a(false);
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            return new ig9(new zwb(context));
        }
        return new ig9(new ThemeActivity.InnerAccentView(context));
    }
}
