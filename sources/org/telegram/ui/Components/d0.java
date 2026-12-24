package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class d0 extends to9 {
    public Context c;
    public ArrayList d;

    @Override
    public final boolean D(vp9 vp9Var) {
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
    public final void t(vp9 vp9Var, int i) {
        int c;
        if (vp9Var.f == 0) {
            boolean z = true;
            p9c p9cVar = (p9c) ((ArrayList) this.d.get(i - 1)).get(0);
            if (p9cVar.e == l8c.ye) {
                c = 0;
            } else {
                c = p9cVar.c();
            }
            j5c j5cVar = (j5c) vp9Var.a;
            j5cVar.a.setText(tpf.c(p9cVar.e));
            j5cVar.b = c;
            if (c != 0) {
                z = false;
            }
            j5cVar.setWillNotDraw(z);
            j5cVar.invalidate();
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View j5cVar;
        Context context = this.c;
        if (i != 0) {
            j5cVar = new View(context);
            j5cVar.setLayoutParams(new hp9(-1, cn.M(56.0f)));
        } else {
            j5cVar = new j5c(context);
            j5cVar.setLayoutParams(new hp9(-1, -2));
        }
        return new vp9(j5cVar);
    }
}
