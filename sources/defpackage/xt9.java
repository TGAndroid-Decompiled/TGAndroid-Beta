package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class xt9 implements Runnable {
    public final byte a = 0;
    public final yt9 b;
    public final zt9 c;
    public final View d;

    public xt9(yt9 yt9Var, zt9 zt9Var, View view) {
        this.b = yt9Var;
        this.c = zt9Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        zt9 zt9Var = this.c;
        yt9 yt9Var = this.b;
        switch (b) {
            case 0:
                yt9Var.getClass();
                if (view != null) {
                    view.post(new xt9(yt9Var, zt9Var, view));
                    return;
                }
                return;
            default:
                if (zt9Var != null) {
                    yt9Var.getClass();
                    xa7 xa7Var = zt9Var.b;
                    if (xa7Var != null) {
                        xa7Var.N0 = true;
                    }
                    ArrayList arrayList = zt9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        iwb iwbVar = (iwb) obj;
                        if (iwbVar instanceof yt9) {
                            ((yt9) iwbVar).x.clear();
                        }
                    }
                } else {
                    yt9Var.x.clear();
                }
                view.invalidate();
                return;
        }
    }

    public xt9(yt9 yt9Var, View view, zt9 zt9Var) {
        this.b = yt9Var;
        this.d = view;
        this.c = zt9Var;
    }
}
