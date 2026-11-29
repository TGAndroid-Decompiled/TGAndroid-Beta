package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class c0 extends t99 {
    public Context c;
    public ArrayList d;

    @Override
    public final boolean D(xa9 xa9Var) {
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
    public final void t(xa9 xa9Var, int i) {
        int c;
        if (xa9Var.f == 0) {
            boolean z = true;
            csb csbVar = (csb) ((ArrayList) this.d.get(i - 1)).get(0);
            if (csbVar.e == brb.Ee) {
                c = 0;
            } else {
                c = csbVar.c();
            }
            aob aobVar = (aob) xa9Var.a;
            aobVar.a.setText(n3f.c(csbVar.e));
            aobVar.b = c;
            if (c != 0) {
                z = false;
            }
            aobVar.setWillNotDraw(z);
            aobVar.invalidate();
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View aobVar;
        Context context = this.c;
        if (i != 0) {
            aobVar = new View(context);
            aobVar.setLayoutParams(new ja9(-1, hm.L(56.0f)));
        } else {
            aobVar = new aob(context);
            aobVar.setLayoutParams(new ja9(-1, -2));
        }
        return new xa9(aobVar);
    }
}
