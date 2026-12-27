package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class d0 extends no9 {
    public Context c;
    public ArrayList d;

    @Override
    public final boolean D(pp9 pp9Var) {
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
    public final void t(pp9 pp9Var, int i) {
        int c;
        if (pp9Var.f == 0) {
            boolean z = true;
            ssd ssdVar = (ssd) ((ArrayList) this.d.get(i - 1)).get(0);
            if (ssdVar.e == ord.ye) {
                c = 0;
            } else {
                c = ssdVar.c();
            }
            ood oodVar = (ood) pp9Var.a;
            oodVar.a.setText(j9h.c(ssdVar.e));
            oodVar.b = c;
            if (c != 0) {
                z = false;
            }
            oodVar.setWillNotDraw(z);
            oodVar.invalidate();
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View oodVar;
        Context context = this.c;
        if (i != 0) {
            oodVar = new View(context);
            oodVar.setLayoutParams(new bp9(-1, an.M(56.0f)));
        } else {
            oodVar = new ood(context);
            oodVar.setLayoutParams(new bp9(-1, -2));
        }
        return new pp9(oodVar);
    }
}
