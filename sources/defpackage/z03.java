package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
public final class z03 implements a78, al9 {
    public final n13 a;

    public z03(n13 n13Var) {
        this.a = n13Var;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean Q() {
        return false;
    }

    @Override
    public final void y(View view, pl9 pl9Var, boolean z, boolean z2) {
        if (pl9Var != null) {
            n13 n13Var = this.a;
            ea3 reactionsWindow = n13Var.P.getReactionsWindow();
            boolean contains = n13Var.o.contains(pl9Var.f);
            ArrayList arrayList = n13Var.o;
            if (contains) {
                if (arrayList.size() > 1) {
                    n13Var.o.remove(pl9Var.f);
                } else {
                    return;
                }
            } else {
                arrayList.add(pl9Var.f);
                if (n13Var.o.size() > 7) {
                    n13Var.o.remove(0);
                }
            }
            n13Var.P.setSelectedEmojis(n13Var.o);
            if (reactionsWindow != null) {
                aa3 aa3Var = reactionsWindow.m;
                n13Var.P.m(null, null, false);
                if (aa3Var != null) {
                    aa3Var.setSelectedReactions(n13Var.o);
                    aa3Var.setRecentReactions(n13Var.P.c0);
                }
                reactionsWindow.d();
            }
        }
    }

    @Override
    public final boolean z() {
        return true;
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        this.a.q = cn.J0(ipdVar, false);
        return ipdVar;
    }

    @Override
    public final void M() {
    }

    @Override
    public final void H(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
