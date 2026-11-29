package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class xn9 implements Runnable {
    public final byte a = 0;
    public final yn9 b;
    public final zn9 c;
    public final View d;

    public xn9(yn9 yn9Var, zn9 zn9Var, View view) {
        this.b = yn9Var;
        this.c = zn9Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        zn9 zn9Var = this.c;
        yn9 yn9Var = this.b;
        switch (b) {
            case 0:
                yn9Var.getClass();
                if (view != null) {
                    view.post(new xn9(yn9Var, zn9Var, view));
                    return;
                }
                return;
            default:
                if (zn9Var != null) {
                    yn9Var.getClass();
                    s67 s67Var = zn9Var.b;
                    if (s67Var != null) {
                        s67Var.N0 = true;
                    }
                    ArrayList arrayList = zn9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        mpb mpbVar = (mpb) obj;
                        if (mpbVar instanceof yn9) {
                            ((yn9) mpbVar).x.clear();
                        }
                    }
                } else {
                    yn9Var.x.clear();
                }
                view.invalidate();
                return;
        }
    }

    public xn9(yn9 yn9Var, View view, zn9 zn9Var) {
        this.b = yn9Var;
        this.d = view;
        this.c = zn9Var;
    }
}
