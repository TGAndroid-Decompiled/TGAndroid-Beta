package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class c0 extends k99 {
    public Context c;
    public ArrayList d;

    @Override
    public final boolean D(na9 na9Var) {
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
    public final void t(na9 na9Var, int i) {
        int c;
        if (na9Var.f == 0) {
            boolean z = true;
            prb prbVar = (prb) ((ArrayList) this.d.get(i - 1)).get(0);
            if (prbVar.e == pqb.Ee) {
                c = 0;
            } else {
                c = prbVar.c();
            }
            onb onbVar = (onb) na9Var.a;
            onbVar.a.setText(b3f.c(prbVar.e));
            onbVar.b = c;
            if (c != 0) {
                z = false;
            }
            onbVar.setWillNotDraw(z);
            onbVar.invalidate();
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        View onbVar;
        Context context = this.c;
        if (i != 0) {
            onbVar = new View(context);
            onbVar.setLayoutParams(new z99(-1, gl.M(56.0f)));
        } else {
            onbVar = new onb(context);
            onbVar.setLayoutParams(new z99(-1, -2));
        }
        return new na9(onbVar);
    }
}
