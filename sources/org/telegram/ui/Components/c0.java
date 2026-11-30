package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class c0 extends qa9 {
    public Context c;
    public ArrayList d;

    @Override
    public final boolean D(ub9 ub9Var) {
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
    public final void t(ub9 ub9Var, int i) {
        int c;
        if (ub9Var.f == 0) {
            boolean z = true;
            xsb xsbVar = (xsb) ((ArrayList) this.d.get(i - 1)).get(0);
            if (xsbVar.e == xrb.Ee) {
                c = 0;
            } else {
                c = xsbVar.c();
            }
            wob wobVar = (wob) ub9Var.a;
            wobVar.a.setText(w4f.c(xsbVar.e));
            wobVar.b = c;
            if (c != 0) {
                z = false;
            }
            wobVar.setWillNotDraw(z);
            wobVar.invalidate();
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        View wobVar;
        Context context = this.c;
        if (i != 0) {
            wobVar = new View(context);
            wobVar.setLayoutParams(new gb9(-1, hl.M(56.0f)));
        } else {
            wobVar = new wob(context);
            wobVar.setLayoutParams(new gb9(-1, -2));
        }
        return new ub9(wobVar);
    }
}
