package org.telegram.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ThemeActivity;
public final class d0 extends jf9 {
    public final Context c;
    public zie d;
    public ArrayList e;
    public final ThemeActivity f;

    public d0(ThemeActivity themeActivity, Context context) {
        this.f = themeActivity;
        this.c = context;
        f();
    }

    @Override
    public final boolean D(kg9 kg9Var) {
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
        zie B0;
        if (this.f.f == 1) {
            B0 = aje.J;
        } else {
            B0 = aje.B0();
        }
        this.d = B0;
        this.e = new ArrayList(this.d.f0);
        super.f();
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        View view = kg9Var.a;
        int d = d(i);
        if (d != 0) {
            if (d != 1) {
                return;
            }
            mje mjeVar = (mje) view;
            zie zieVar = this.d;
            int i2 = mje.c;
            mjeVar.getClass();
            if (zieVar.a0 >= 8) {
                mjeVar.b = new int[]{zieVar.j(6), zieVar.j(4), zieVar.j(7), zieVar.j(2), zieVar.j(0), zieVar.j(5), zieVar.j(3)};
                return;
            } else {
                mjeVar.b = new int[7];
                return;
            }
        }
        ThemeActivity.InnerAccentView innerAccentView = (ThemeActivity.InnerAccentView) view;
        innerAccentView.d = this.d;
        innerAccentView.e = (yie) this.e.get(i);
        innerAccentView.a(false);
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        if (i != 0) {
            return new kg9(new mje(context));
        }
        return new kg9(new ThemeActivity.InnerAccentView(context));
    }
}
