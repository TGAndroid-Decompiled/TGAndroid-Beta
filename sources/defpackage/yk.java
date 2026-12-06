package defpackage;

import android.view.View;
public final class yk implements xu3 {
    public final byte a = 0;
    public final float b;
    public final Object c;
    public final Object d;

    public yk(float f, View view, Runnable runnable) {
        this.c = runnable;
        this.d = view;
        this.b = f;
    }

    @Override
    public final void a(jxa jxaVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.d;
        float f3 = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                Runnable runnable = (Runnable) obj2;
                View view = (View) obj;
                if (runnable != null) {
                    runnable.run();
                }
                view.setTranslationX(f3);
                view.setTag(2131296665, null);
                view.setTag(2131296666, null);
                return;
            default:
                qx4 qx4Var = (qx4) obj2;
                nx4 nx4Var = (nx4) obj;
                px4 px4Var = qx4Var.h1;
                if (!z) {
                    px4Var.setTranslationY(f3);
                    px4Var.L = false;
                    qx4Var.j1 = null;
                    qx4Var.k1 = null;
                    if (nx4Var != null) {
                        nx4Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public yk(qx4 qx4Var, float f, nx4 nx4Var) {
        this.c = qx4Var;
        this.b = f;
        this.d = nx4Var;
    }
}
