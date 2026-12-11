package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class c0 extends xe9 {
    public Context c;
    public ArrayList d;

    @Override
    public final boolean D(zf9 zf9Var) {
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
    public final void t(zf9 zf9Var, int i) {
        int c;
        if (zf9Var.f == 0) {
            boolean z = true;
            jxb jxbVar = (jxb) ((ArrayList) this.d.get(i - 1)).get(0);
            if (jxbVar.e == jwb.Ee) {
                c = 0;
            } else {
                c = jxbVar.c();
            }
            itb itbVar = (itb) zf9Var.a;
            itbVar.a.setText(j9f.c(jxbVar.e));
            itbVar.b = c;
            if (c != 0) {
                z = false;
            }
            itbVar.setWillNotDraw(z);
            itbVar.invalidate();
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View itbVar;
        Context context = this.c;
        if (i != 0) {
            itbVar = new View(context);
            itbVar.setLayoutParams(new lf9(-1, am.M(56.0f)));
        } else {
            itbVar = new itb(context);
            itbVar.setLayoutParams(new lf9(-1, -2));
        }
        return new zf9(itbVar);
    }
}
