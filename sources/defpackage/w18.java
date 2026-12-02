package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
public final class w18 extends zf9 {
    public final sgb F;

    public w18(sgb sgbVar, Context context, m28 m28Var, Bitmap bitmap, Bitmap bitmap2, qm0 qm0Var) {
        super(context, m28Var, bitmap, bitmap2, qm0Var);
        this.F = sgbVar;
    }

    @Override
    public final void g(t11 t11Var) {
        int indexOf = t11.a.indexOf(t11Var);
        int i = indexOf + 1;
        if (i <= 1) {
            indexOf = i;
        }
        sgb sgbVar = this.F;
        sgbVar.e1.b(indexOf);
        sgbVar.s(t11Var);
    }
}
