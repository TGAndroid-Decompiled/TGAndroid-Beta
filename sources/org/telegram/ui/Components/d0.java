package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class d0 extends an9 {
    public Context c;
    public ArrayList d;

    @Override
    public final boolean D(co9 co9Var) {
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
    public final void t(co9 co9Var, int i) {
        int c;
        if (co9Var.f == 0) {
            boolean z = true;
            o7c o7cVar = (o7c) ((ArrayList) this.d.get(i - 1)).get(0);
            if (o7cVar.e == j6c.ye) {
                c = 0;
            } else {
                c = o7cVar.c();
            }
            i3c i3cVar = (i3c) co9Var.a;
            i3cVar.a.setText(gnf.c(o7cVar.e));
            i3cVar.b = c;
            if (c != 0) {
                z = false;
            }
            i3cVar.setWillNotDraw(z);
            i3cVar.invalidate();
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View i3cVar;
        Context context = this.c;
        if (i != 0) {
            i3cVar = new View(context);
            i3cVar.setLayoutParams(new on9(-1, cm.M(56.0f)));
        } else {
            i3cVar = new i3c(context);
            i3cVar.setLayoutParams(new on9(-1, -2));
        }
        return new co9(i3cVar);
    }
}
