package defpackage;

import android.content.Context;
public final class z81 extends c81 {
    public final a91 i0;

    public z81(a91 a91Var, Context context) {
        super(context, 11, c81.d0, 0, c81.e0);
        this.i0 = a91Var;
    }

    @Override
    public final void c(int i, boolean z) {
        c91 c91Var = (c91) this.i0.f;
        if (!z) {
            c91Var.b.t1();
            return;
        }
        int i2 = -1;
        if (i == 8) {
            i = -1;
        }
        int i3 = 0;
        while (true) {
            if (i3 < c91Var.j0.size()) {
                y81 y81Var = (y81) c91Var.j0.get(i3);
                if (y81Var != null && y81Var.a == 11 && y81Var.f == i) {
                    i2 = i3;
                    break;
                }
                i3++;
            } else {
                break;
            }
        }
        if (i2 >= 0) {
            c91Var.b.k1(new ue(i2, (byte) 2), 0, true);
        } else {
            c91Var.b.t1();
        }
    }
}
