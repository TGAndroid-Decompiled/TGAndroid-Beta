package defpackage;

import android.view.View;
import java.io.Serializable;
public final class xr2 implements ohe, ys7 {
    public final bs2 a;

    @Override
    public final void a(String str) {
        bs2 bs2Var = this.a;
        bs2Var.getMessagesController().O0(Long.valueOf(-bs2Var.b));
        bs2Var.showDialog(new ur2(bs2Var.getParentActivity(), null, bs2Var.b, new pw1(bs2Var, str, (byte) 11)));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.j0((lce) obj);
    }
}
