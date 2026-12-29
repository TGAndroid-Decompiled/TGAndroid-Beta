package defpackage;

import android.content.Context;
public final class yfg implements Runnable {
    public final byte a;
    public final ugg b;

    public yfg(ugg uggVar, byte b) {
        this.a = b;
        this.b = uggVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ugg uggVar = this.b;
        switch (b) {
            case 0:
                ul9 ul9Var = uggVar.e;
                x37 x37Var = (x37) ul9Var.c;
                if (x37Var == null) {
                    x37Var = x37.d((Context) ul9Var.b);
                    ul9Var.c = x37Var;
                }
                x37Var.h(uggVar);
                return;
            default:
                uggVar.n();
                return;
        }
    }
}
