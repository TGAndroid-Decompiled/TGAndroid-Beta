package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class c0 extends dg9 {
    public Context c;
    public ArrayList d;

    @Override
    public final boolean D(fh9 fh9Var) {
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
    public final void t(fh9 fh9Var, int i) {
        int c;
        if (fh9Var.f == 0) {
            boolean z = true;
            izb izbVar = (izb) ((ArrayList) this.d.get(i - 1)).get(0);
            if (izbVar.e == eyb.ye) {
                c = 0;
            } else {
                c = izbVar.c();
            }
            fvb fvbVar = (fvb) fh9Var.a;
            fvbVar.a.setText(rbf.c(izbVar.e));
            fvbVar.b = c;
            if (c != 0) {
                z = false;
            }
            fvbVar.setWillNotDraw(z);
            fvbVar.invalidate();
        }
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        View fvbVar;
        Context context = this.c;
        if (i != 0) {
            fvbVar = new View(context);
            fvbVar.setLayoutParams(new rg9(-1, bm.M(56.0f)));
        } else {
            fvbVar = new fvb(context);
            fvbVar.setLayoutParams(new rg9(-1, -2));
        }
        return new fh9(fvbVar);
    }
}
