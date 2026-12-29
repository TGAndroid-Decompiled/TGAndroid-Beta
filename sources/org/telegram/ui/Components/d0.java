package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class d0 extends bh9 {
    public Context c;
    public ArrayList d;

    @Override
    public final boolean D(ci9 ci9Var) {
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
    public final void t(ci9 ci9Var, int i) {
        int c;
        if (ci9Var.f == 0) {
            boolean z = true;
            cne cneVar = (cne) ((ArrayList) this.d.get(i - 1)).get(0);
            if (cneVar.e == yle.ye) {
                c = 0;
            } else {
                c = cneVar.c();
            }
            wie wieVar = (wie) ci9Var.a;
            wieVar.a.setText(y3i.c(cneVar.e));
            wieVar.b = c;
            if (c != 0) {
                z = false;
            }
            wieVar.setWillNotDraw(z);
            wieVar.invalidate();
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        View wieVar;
        Context context = this.c;
        if (i != 0) {
            wieVar = new View(context);
            wieVar.setLayoutParams(new oh9(-1, nm.M(56.0f)));
        } else {
            wieVar = new wie(context);
            wieVar.setLayoutParams(new oh9(-1, -2));
        }
        return new ci9(wieVar);
    }
}
