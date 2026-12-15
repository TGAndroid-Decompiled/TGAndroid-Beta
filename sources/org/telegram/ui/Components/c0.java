package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class c0 extends fg9 {
    public Context c;
    public ArrayList d;

    @Override
    public final boolean D(hh9 hh9Var) {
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
    public final void t(hh9 hh9Var, int i) {
        int c;
        if (hh9Var.f == 0) {
            boolean z = true;
            kzb kzbVar = (kzb) ((ArrayList) this.d.get(i - 1)).get(0);
            if (kzbVar.e == gyb.ye) {
                c = 0;
            } else {
                c = kzbVar.c();
            }
            hvb hvbVar = (hvb) hh9Var.a;
            hvbVar.a.setText(tbf.c(kzbVar.e));
            hvbVar.b = c;
            if (c != 0) {
                z = false;
            }
            hvbVar.setWillNotDraw(z);
            hvbVar.invalidate();
        }
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        View hvbVar;
        Context context = this.c;
        if (i != 0) {
            hvbVar = new View(context);
            hvbVar.setLayoutParams(new tg9(-1, bm.M(56.0f)));
        } else {
            hvbVar = new hvb(context);
            hvbVar.setLayoutParams(new tg9(-1, -2));
        }
        return new hh9(hvbVar);
    }
}
