package defpackage;

import android.view.View;
import java.io.Serializable;
public final class wp8 implements nd, dkc {
    public final byte a;
    public final xp8 b;

    public wp8(xp8 xp8Var, byte b) {
        this.a = b;
        this.b = xp8Var;
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((rfc) obj).d == 1) {
            hsb hsbVar = (hsb) view;
            boolean z = !hsbVar.e.h;
            xp8 xp8Var = this.b;
            xp8Var.n = z;
            hsbVar.setChecked(z);
            xp8Var.d.g3.O(true);
            xp8Var.Z(true);
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        xp8 xp8Var = this.b;
        switch (b) {
            case 0:
                xp8Var.d0();
                return;
            default:
                xp8Var.finishFragment();
                return;
        }
    }
}
