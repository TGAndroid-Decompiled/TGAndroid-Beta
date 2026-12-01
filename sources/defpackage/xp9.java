package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class xp9 implements Runnable {
    public final byte a = 0;
    public final yp9 b;
    public final zp9 c;
    public final View d;

    public xp9(yp9 yp9Var, zp9 zp9Var, View view) {
        this.b = yp9Var;
        this.c = zp9Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        zp9 zp9Var = this.c;
        yp9 yp9Var = this.b;
        switch (b) {
            case 0:
                yp9Var.getClass();
                if (view != null) {
                    view.post(new xp9(yp9Var, zp9Var, view));
                    return;
                }
                return;
            default:
                if (zp9Var != null) {
                    yp9Var.getClass();
                    a87 a87Var = zp9Var.b;
                    if (a87Var != null) {
                        a87Var.N0 = true;
                    }
                    ArrayList arrayList = zp9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        orb orbVar = (orb) obj;
                        if (orbVar instanceof yp9) {
                            ((yp9) orbVar).x.clear();
                        }
                    }
                } else {
                    yp9Var.x.clear();
                }
                view.invalidate();
                return;
        }
    }

    public xp9(yp9 yp9Var, View view, zp9 zp9Var) {
        this.b = yp9Var;
        this.d = view;
        this.c = zp9Var;
    }
}
