package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class c0 extends ai9 {
    public Context c;
    public ArrayList d;

    @Override
    public final boolean D(cj9 cj9Var) {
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
    public final void t(cj9 cj9Var, int i) {
        int c;
        if (cj9Var.f == 0) {
            boolean z = true;
            t1c t1cVar = (t1c) ((ArrayList) this.d.get(i - 1)).get(0);
            if (t1cVar.e == p0c.ye) {
                c = 0;
            } else {
                c = t1cVar.c();
            }
            nxb nxbVar = (nxb) cj9Var.a;
            nxbVar.a.setText(xef.c(t1cVar.e));
            nxbVar.b = c;
            if (c != 0) {
                z = false;
            }
            nxbVar.setWillNotDraw(z);
            nxbVar.invalidate();
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View nxbVar;
        Context context = this.c;
        if (i != 0) {
            nxbVar = new View(context);
            nxbVar.setLayoutParams(new oi9(-1, bm.M(56.0f)));
        } else {
            nxbVar = new nxb(context);
            nxbVar.setLayoutParams(new oi9(-1, -2));
        }
        return new cj9(nxbVar);
    }
}
