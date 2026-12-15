package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class c0 extends cg9 {
    public Context c;
    public ArrayList d;

    @Override
    public final boolean D(eh9 eh9Var) {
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
    public final void t(eh9 eh9Var, int i) {
        int c;
        if (eh9Var.f == 0) {
            boolean z = true;
            gzb gzbVar = (gzb) ((ArrayList) this.d.get(i - 1)).get(0);
            if (gzbVar.e == cyb.ye) {
                c = 0;
            } else {
                c = gzbVar.c();
            }
            dvb dvbVar = (dvb) eh9Var.a;
            dvbVar.a.setText(pbf.c(gzbVar.e));
            dvbVar.b = c;
            if (c != 0) {
                z = false;
            }
            dvbVar.setWillNotDraw(z);
            dvbVar.invalidate();
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        View dvbVar;
        Context context = this.c;
        if (i != 0) {
            dvbVar = new View(context);
            dvbVar.setLayoutParams(new qg9(-1, bm.M(56.0f)));
        } else {
            dvbVar = new dvb(context);
            dvbVar.setLayoutParams(new qg9(-1, -2));
        }
        return new eh9(dvbVar);
    }
}
