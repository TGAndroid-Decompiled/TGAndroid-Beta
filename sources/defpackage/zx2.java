package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class zx2 implements c08, uc9 {
    public final my2 a;

    public zx2(my2 my2Var) {
        this.a = my2Var;
    }

    @Override
    public final void B(View view, id9 id9Var, boolean z, boolean z2) {
        if (id9Var != null) {
            my2 my2Var = this.a;
            b73 reactionsWindow = my2Var.P.getReactionsWindow();
            boolean contains = my2Var.o.contains(id9Var.f);
            ArrayList arrayList = my2Var.o;
            if (contains) {
                if (arrayList.size() > 1) {
                    my2Var.o.remove(id9Var.f);
                } else {
                    return;
                }
            } else {
                arrayList.add(id9Var.f);
                if (my2Var.o.size() > 7) {
                    my2Var.o.remove(0);
                }
            }
            my2Var.P.setSelectedEmojis(my2Var.o);
            if (reactionsWindow != null) {
                x63 x63Var = reactionsWindow.m;
                my2Var.P.m(null, null, false);
                if (x63Var != null) {
                    x63Var.setSelectedReactions(my2Var.o);
                    x63Var.setRecentReactions(my2Var.P.c0);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override
    public final boolean J() {
        return true;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final boolean n0() {
        return false;
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        this.a.q = nm.J0(g0gVar, false);
        return g0gVar;
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void Z(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
