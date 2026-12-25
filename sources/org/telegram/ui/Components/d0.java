package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class d0 extends tn9 {
    public Context c;
    public ArrayList d;

    @Override
    public final boolean D(vo9 vo9Var) {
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
    public final void t(vo9 vo9Var, int i) {
        int c;
        if (vo9Var.f == 0) {
            boolean z = true;
            h8c h8cVar = (h8c) ((ArrayList) this.d.get(i - 1)).get(0);
            if (h8cVar.e == d7c.ye) {
                c = 0;
            } else {
                c = h8cVar.c();
            }
            d4c d4cVar = (d4c) vo9Var.a;
            d4cVar.a.setText(nof.c(h8cVar.e));
            d4cVar.b = c;
            if (c != 0) {
                z = false;
            }
            d4cVar.setWillNotDraw(z);
            d4cVar.invalidate();
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        View d4cVar;
        Context context = this.c;
        if (i != 0) {
            d4cVar = new View(context);
            d4cVar.setLayoutParams(new ho9(-1, cn.M(56.0f)));
        } else {
            d4cVar = new d4c(context);
            d4cVar.setLayoutParams(new ho9(-1, -2));
        }
        return new vo9(d4cVar);
    }
}
