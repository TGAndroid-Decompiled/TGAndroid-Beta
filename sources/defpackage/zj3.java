package defpackage;

import android.graphics.Point;
import android.view.View;
import java.util.ArrayList;
public final class zj3 implements fh5, td9 {
    public final xl3 a;

    public zj3(xl3 xl3Var) {
        this.a = xl3Var;
    }

    @Override
    public final void a(gh5 gh5Var, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(fk7.a(-j, 0L));
        xl3 xl3Var = this.a;
        rl3 rl3Var = xl3Var.E2;
        if (xl3Var.D2) {
            xl3Var.removeSelfFromStack();
        }
        rl3Var.s(xl3Var, arrayList, null, true, xl3Var.L2, xl3Var.M2, xl3Var.N2, null);
    }

    @Override
    public final boolean mo5c(float f, float f2, int i, View view) {
        boolean z = view instanceof c29;
        xl3 xl3Var = this.a;
        if (z) {
            c29 c29Var = (c29) view;
            if (c29Var.o0) {
                xl3Var.i5(c29Var.getDialogId(), view);
                return true;
            }
        }
        el3 el3Var = xl3Var.D0;
        j3a j3aVar = el3Var.b0;
        return xl3Var.D4(view, i, f, el3Var.e0);
    }

    @Override
    public final void j() {
        Point point = ul.q;
        if (point.x > point.y) {
            this.a.finishPreviewFragment();
        }
    }

    @Override
    public final void o(float f) {
        Point point = ul.q;
        if (point.x > point.y) {
            this.a.movePreviewFragment(f);
        }
    }
}
