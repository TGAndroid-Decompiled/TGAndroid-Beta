package defpackage;

import android.view.View;
public final class x97 implements hd9 {
    public final aa7 a;

    public x97(aa7 aa7Var) {
        this.a = aa7Var;
    }

    @Override
    public final void c(int i, View view) {
        aa7 aa7Var = this.a;
        if (aa7Var.a == 1 && aa7Var.r.f.size() > 1) {
            int f1 = ((e97) aa7Var.r.f.get(i)).f1();
            boolean z = aa7Var.r.g.get(f1, false);
            boolean z2 = !z;
            if (aa7Var.r.g.size() != 1 || !z) {
                g97 g97Var = aa7Var.r;
                if (z) {
                    g97Var.g.delete(f1);
                } else {
                    g97Var.g.put(f1, z2);
                }
                if (view instanceof ld2) {
                    ((ld2) view).o3(z2, z2, true);
                }
                aa7Var.l(true);
            }
        }
    }
}
