package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class c0 extends be9 {
    public Context c;
    public ArrayList d;

    @Override
    public final boolean D(ef9 ef9Var) {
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
    public final void t(ef9 ef9Var, int i) {
        int c;
        if (ef9Var.f == 0) {
            boolean z = true;
            swb swbVar = (swb) ((ArrayList) this.d.get(i - 1)).get(0);
            if (swbVar.e == svb.Ee) {
                c = 0;
            } else {
                c = swbVar.c();
            }
            rsb rsbVar = (rsb) ef9Var.a;
            rsbVar.a.setText(x8f.c(swbVar.e));
            rsbVar.b = c;
            if (c != 0) {
                z = false;
            }
            rsbVar.setWillNotDraw(z);
            rsbVar.invalidate();
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        View rsbVar;
        Context context = this.c;
        if (i != 0) {
            rsbVar = new View(context);
            rsbVar.setLayoutParams(new qe9(-1, ul.M(56.0f)));
        } else {
            rsbVar = new rsb(context);
            rsbVar.setLayoutParams(new qe9(-1, -2));
        }
        return new ef9(rsbVar);
    }
}
