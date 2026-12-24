package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class yv9 implements Runnable {
    public final byte a = 0;
    public final zv9 b;
    public final aw9 c;
    public final View d;

    public yv9(zv9 zv9Var, aw9 aw9Var, View view) {
        this.b = zv9Var;
        this.c = aw9Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        aw9 aw9Var = this.c;
        zv9 zv9Var = this.b;
        switch (b) {
            case 0:
                zv9Var.getClass();
                if (view != null) {
                    view.post(new yv9(zv9Var, aw9Var, view));
                    return;
                }
                return;
            default:
                if (aw9Var != null) {
                    zv9Var.getClass();
                    fc7 fc7Var = aw9Var.b;
                    if (fc7Var != null) {
                        fc7Var.N0 = true;
                    }
                    ArrayList arrayList = aw9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        azb azbVar = (azb) obj;
                        if (azbVar instanceof zv9) {
                            ((zv9) azbVar).x.clear();
                        }
                    }
                } else {
                    zv9Var.x.clear();
                }
                view.invalidate();
                return;
        }
    }

    public yv9(zv9 zv9Var, View view, aw9 aw9Var) {
        this.b = zv9Var;
        this.d = view;
        this.c = aw9Var;
    }
}
