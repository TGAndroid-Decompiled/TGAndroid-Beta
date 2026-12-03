package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class c0 extends lc9 {
    public Context c;
    public ArrayList d;

    @Override
    public final boolean D(pd9 pd9Var) {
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
    public final void t(pd9 pd9Var, int i) {
        int c;
        if (pd9Var.f == 0) {
            boolean z = true;
            wub wubVar = (wub) ((ArrayList) this.d.get(i - 1)).get(0);
            if (wubVar.e == wtb.Ee) {
                c = 0;
            } else {
                c = wubVar.c();
            }
            xqb xqbVar = (xqb) pd9Var.a;
            xqbVar.a.setText(y6f.c(wubVar.e));
            xqbVar.b = c;
            if (c != 0) {
                z = false;
            }
            xqbVar.setWillNotDraw(z);
            xqbVar.invalidate();
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View xqbVar;
        Context context = this.c;
        if (i != 0) {
            xqbVar = new View(context);
            xqbVar.setLayoutParams(new bd9(-1, pl.M(56.0f)));
        } else {
            xqbVar = new xqb(context);
            xqbVar.setLayoutParams(new bd9(-1, -2));
        }
        return new pd9(xqbVar);
    }
}
