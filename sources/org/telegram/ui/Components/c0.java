package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class c0 extends pb9 {
    public Context c;
    public ArrayList d;

    @Override
    public final boolean D(vc9 vc9Var) {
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
    public final void t(vc9 vc9Var, int i) {
        int c;
        if (vc9Var.f == 0) {
            boolean z = true;
            ztb ztbVar = (ztb) ((ArrayList) this.d.get(i - 1)).get(0);
            if (ztbVar.e == zsb.Ee) {
                c = 0;
            } else {
                c = ztbVar.c();
            }
            zpb zpbVar = (zpb) vc9Var.a;
            zpbVar.a.setText(w5f.c(ztbVar.e));
            zpbVar.b = c;
            if (c != 0) {
                z = false;
            }
            zpbVar.setWillNotDraw(z);
            zpbVar.invalidate();
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        View zpbVar;
        Context context = this.c;
        if (i != 0) {
            zpbVar = new View(context);
            zpbVar.setLayoutParams(new hc9(-1, gl.M(56.0f)));
        } else {
            zpbVar = new zpb(context);
            zpbVar.setLayoutParams(new hc9(-1, -2));
        }
        return new vc9(zpbVar);
    }
}
