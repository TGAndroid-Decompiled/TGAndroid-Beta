package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class zp9 implements Runnable {
    public final byte a = 0;
    public final aq9 b;
    public final bq9 c;
    public final View d;

    public zp9(aq9 aq9Var, bq9 bq9Var, View view) {
        this.b = aq9Var;
        this.c = bq9Var;
        this.d = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.d;
        bq9 bq9Var = this.c;
        aq9 aq9Var = this.b;
        switch (b) {
            case 0:
                aq9Var.getClass();
                if (view != null) {
                    view.post(new zp9(aq9Var, bq9Var, view));
                    return;
                }
                return;
            default:
                if (bq9Var != null) {
                    aq9Var.getClass();
                    z77 z77Var = bq9Var.b;
                    if (z77Var != null) {
                        z77Var.N0 = true;
                    }
                    ArrayList arrayList = bq9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        qrb qrbVar = (qrb) obj;
                        if (qrbVar instanceof aq9) {
                            ((aq9) qrbVar).x.clear();
                        }
                    }
                } else {
                    aq9Var.x.clear();
                }
                view.invalidate();
                return;
        }
    }

    public zp9(aq9 aq9Var, View view, bq9 bq9Var) {
        this.b = aq9Var;
        this.d = view;
        this.c = bq9Var;
    }
}
