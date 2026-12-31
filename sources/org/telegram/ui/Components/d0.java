package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class d0 extends qb9 {
    public Context c;
    public ArrayList d;

    @Override
    public final boolean D(rc9 rc9Var) {
        return true;
    }

    @Override
    public final int b() {
        ArrayList arrayList = this.d;
        if (arrayList.isEmpty()) {
            return 0;
        }
        return arrayList.size() + 1;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        int c;
        if (rc9Var.f == 0) {
            boolean z = true;
            dwe dweVar = (dwe) ((ArrayList) this.d.get(i - 1)).get(0);
            if (dweVar.e == ave.ye) {
                c = 0;
            } else {
                c = dweVar.c();
            }
            yre yreVar = (yre) rc9Var.a;
            yreVar.a.setText(vci.c(dweVar.e));
            yreVar.b = c;
            if (c != 0) {
                z = false;
            }
            yreVar.setWillNotDraw(z);
            yreVar.invalidate();
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        View yreVar;
        Context context = this.c;
        if (i != 0) {
            yreVar = new View(context);
            yreVar.setLayoutParams(new dc9(-1, pm.M(56.0f)));
        } else {
            yreVar = new yre(context);
            yreVar.setLayoutParams(new dc9(-1, -2));
        }
        return new rc9(yreVar);
    }
}
