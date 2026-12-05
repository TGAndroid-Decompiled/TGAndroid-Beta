package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class w26 extends eh9 {
    public final Bitmap F;
    public final ri8 G;

    public w26(ri8 ri8Var, Context context, u38 u38Var, Bitmap bitmap, Bitmap bitmap2) {
        super(context, u38Var, bitmap, null, null);
        this.G = ri8Var;
        this.F = bitmap2;
    }

    @Override
    public final void g(u11 u11Var) {
        int indexOf = u11.a.indexOf(u11Var);
        int i = indexOf + 1;
        if (i <= 1 || this.F != null) {
            indexOf = i;
        }
        ri8 ri8Var = this.G;
        ri8Var.n1.b(indexOf);
        ri8Var.s(u11Var);
    }
}
