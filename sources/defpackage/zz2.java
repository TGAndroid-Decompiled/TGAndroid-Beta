package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class zz2 implements i68, gk9 {
    public final n03 a;

    public zz2(n03 n03Var) {
        this.a = n03Var;
    }

    @Override
    public final boolean A() {
        return true;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        this.a.q = cm.I0(codVar, false);
        return codVar;
    }

    @Override
    public final boolean S() {
        return false;
    }

    @Override
    public final void z(View view, vk9 vk9Var, boolean z, boolean z2) {
        if (vk9Var != null) {
            n03 n03Var = this.a;
            c93 reactionsWindow = n03Var.P.getReactionsWindow();
            boolean contains = n03Var.o.contains(vk9Var.f);
            ArrayList arrayList = n03Var.o;
            if (contains) {
                if (arrayList.size() > 1) {
                    n03Var.o.remove(vk9Var.f);
                } else {
                    return;
                }
            } else {
                arrayList.add(vk9Var.f);
                if (n03Var.o.size() > 7) {
                    n03Var.o.remove(0);
                }
            }
            n03Var.P.setSelectedEmojis(n03Var.o);
            if (reactionsWindow != null) {
                y83 y83Var = reactionsWindow.m;
                n03Var.P.m(null, null, false);
                if (y83Var != null) {
                    y83Var.setSelectedReactions(n03Var.o);
                    y83Var.setRecentReactions(n03Var.P.c0);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override
    public final void O() {
    }

    @Override
    public final void K(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
