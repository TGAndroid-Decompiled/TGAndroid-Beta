package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class c0 extends tb9 {
    public Context c;
    public ArrayList d;

    @Override
    public final boolean D(zc9 zc9Var) {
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
    public final void t(zc9 zc9Var, int i) {
        int c;
        if (zc9Var.f == 0) {
            boolean z = true;
            eub eubVar = (eub) ((ArrayList) this.d.get(i - 1)).get(0);
            if (eubVar.e == etb.Ee) {
                c = 0;
            } else {
                c = eubVar.c();
            }
            eqb eqbVar = (eqb) zc9Var.a;
            eqbVar.a.setText(a6f.c(eubVar.e));
            eqbVar.b = c;
            if (c != 0) {
                z = false;
            }
            eqbVar.setWillNotDraw(z);
            eqbVar.invalidate();
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        View eqbVar;
        Context context = this.c;
        if (i != 0) {
            eqbVar = new View(context);
            eqbVar.setLayoutParams(new lc9(-1, gl.M(56.0f)));
        } else {
            eqbVar = new eqb(context);
            eqbVar.setLayoutParams(new lc9(-1, -2));
        }
        return new zc9(eqbVar);
    }
}
