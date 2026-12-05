package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class c0 extends sd9 {
    public Context c;
    public ArrayList d;

    @Override
    public final boolean D(ue9 ue9Var) {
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
    public final void t(ue9 ue9Var, int i) {
        int c;
        if (ue9Var.f == 0) {
            boolean z = true;
            lwb lwbVar = (lwb) ((ArrayList) this.d.get(i - 1)).get(0);
            if (lwbVar.e == lvb.Ee) {
                c = 0;
            } else {
                c = lwbVar.c();
            }
            ksb ksbVar = (ksb) ue9Var.a;
            ksbVar.a.setText(s8f.c(lwbVar.e));
            ksbVar.b = c;
            if (c != 0) {
                z = false;
            }
            ksbVar.setWillNotDraw(z);
            ksbVar.invalidate();
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        View ksbVar;
        Context context = this.c;
        if (i != 0) {
            ksbVar = new View(context);
            ksbVar.setLayoutParams(new ge9(-1, pl.M(56.0f)));
        } else {
            ksbVar = new ksb(context);
            ksbVar.setLayoutParams(new ge9(-1, -2));
        }
        return new ue9(ksbVar);
    }
}
