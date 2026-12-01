package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class c0 extends sb9 {
    public Context c;
    public ArrayList d;

    @Override
    public final boolean D(yc9 yc9Var) {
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
    public final void t(yc9 yc9Var, int i) {
        int c;
        if (yc9Var.f == 0) {
            boolean z = true;
            cub cubVar = (cub) ((ArrayList) this.d.get(i - 1)).get(0);
            if (cubVar.e == ctb.Ee) {
                c = 0;
            } else {
                c = cubVar.c();
            }
            cqb cqbVar = (cqb) yc9Var.a;
            cqbVar.a.setText(z5f.c(cubVar.e));
            cqbVar.b = c;
            if (c != 0) {
                z = false;
            }
            cqbVar.setWillNotDraw(z);
            cqbVar.invalidate();
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        View cqbVar;
        Context context = this.c;
        if (i != 0) {
            cqbVar = new View(context);
            cqbVar.setLayoutParams(new kc9(-1, gl.M(56.0f)));
        } else {
            cqbVar = new cqb(context);
            cqbVar.setLayoutParams(new kc9(-1, -2));
        }
        return new yc9(cqbVar);
    }
}
