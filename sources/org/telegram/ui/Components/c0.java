package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class c0 extends kc9 {
    public Context c;
    public ArrayList d;

    @Override
    public final boolean D(od9 od9Var) {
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
    public final void t(od9 od9Var, int i) {
        int c;
        if (od9Var.f == 0) {
            boolean z = true;
            wub wubVar = (wub) ((ArrayList) this.d.get(i - 1)).get(0);
            if (wubVar.e == wtb.Ee) {
                c = 0;
            } else {
                c = wubVar.c();
            }
            wqb wqbVar = (wqb) od9Var.a;
            wqbVar.a.setText(y6f.c(wubVar.e));
            wqbVar.b = c;
            if (c != 0) {
                z = false;
            }
            wqbVar.setWillNotDraw(z);
            wqbVar.invalidate();
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        View wqbVar;
        Context context = this.c;
        if (i != 0) {
            wqbVar = new View(context);
            wqbVar.setLayoutParams(new ad9(-1, ol.M(56.0f)));
        } else {
            wqbVar = new wqb(context);
            wqbVar.setLayoutParams(new ad9(-1, -2));
        }
        return new od9(wqbVar);
    }
}
