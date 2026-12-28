package org.telegram.ui.Components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class d0 extends jf9 {
    public Context c;
    public ArrayList d;

    @Override
    public final boolean D(kg9 kg9Var) {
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
    public final void t(kg9 kg9Var, int i) {
        int c;
        if (kg9Var.f == 0) {
            boolean z = true;
            eke ekeVar = (eke) ((ArrayList) this.d.get(i - 1)).get(0);
            if (ekeVar.e == aje.ye) {
                c = 0;
            } else {
                c = ekeVar.c();
            }
            age ageVar = (age) kg9Var.a;
            ageVar.a.setText(g0i.c(ekeVar.e));
            ageVar.b = c;
            if (c != 0) {
                z = false;
            }
            ageVar.setWillNotDraw(z);
            ageVar.invalidate();
        }
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View ageVar;
        Context context = this.c;
        if (i != 0) {
            ageVar = new View(context);
            ageVar.setLayoutParams(new wf9(-1, nm.M(56.0f)));
        } else {
            ageVar = new age(context);
            ageVar.setLayoutParams(new wf9(-1, -2));
        }
        return new kg9(ageVar);
    }
}
