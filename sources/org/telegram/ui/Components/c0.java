package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class c0 extends zf9 {
    public Context c;
    public ArrayList d;

    @Override
    public final boolean D(bh9 bh9Var) {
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
    public final void t(bh9 bh9Var, int i) {
        int c;
        if (bh9Var.f == 0) {
            boolean z = true;
            zyb zybVar = (zyb) ((ArrayList) this.d.get(i - 1)).get(0);
            if (zybVar.e == vxb.ye) {
                c = 0;
            } else {
                c = zybVar.c();
            }
            wub wubVar = (wub) bh9Var.a;
            wubVar.a.setText(fbf.c(zybVar.e));
            wubVar.b = c;
            if (c != 0) {
                z = false;
            }
            wubVar.setWillNotDraw(z);
            wubVar.invalidate();
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        View wubVar;
        Context context = this.c;
        if (i != 0) {
            wubVar = new View(context);
            wubVar.setLayoutParams(new ng9(-1, bm.M(56.0f)));
        } else {
            wubVar = new wub(context);
            wubVar.setLayoutParams(new ng9(-1, -2));
        }
        return new bh9(wubVar);
    }
}
