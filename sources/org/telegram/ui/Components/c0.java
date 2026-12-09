package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class c0 extends gf9 {
    public Context c;
    public ArrayList d;

    @Override
    public final boolean D(ig9 ig9Var) {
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
    public final void t(ig9 ig9Var, int i) {
        int c;
        if (ig9Var.f == 0) {
            boolean z = true;
            nxb nxbVar = (nxb) ((ArrayList) this.d.get(i - 1)).get(0);
            if (nxbVar.e == nwb.Ee) {
                c = 0;
            } else {
                c = nxbVar.c();
            }
            ntb ntbVar = (ntb) ig9Var.a;
            ntbVar.a.setText(s9f.c(nxbVar.e));
            ntbVar.b = c;
            if (c != 0) {
                z = false;
            }
            ntbVar.setWillNotDraw(z);
            ntbVar.invalidate();
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View ntbVar;
        Context context = this.c;
        if (i != 0) {
            ntbVar = new View(context);
            ntbVar.setLayoutParams(new uf9(-1, bm.M(56.0f)));
        } else {
            ntbVar = new ntb(context);
            ntbVar.setLayoutParams(new uf9(-1, -2));
        }
        return new ig9(ntbVar);
    }
}
