package defpackage;

import android.view.View;
import java.io.Serializable;
public final class xn2 implements lgc, sh7 {
    public final ao2 a;

    @Override
    public final void a(String str) {
        ao2 ao2Var = this.a;
        ao2Var.getMessagesController().M0(Long.valueOf(-ao2Var.b));
        ao2Var.showDialog(new un2(ao2Var.getParentActivity(), null, ao2Var.b, new ux1(ao2Var, str, (byte) 9)));
    }

    @Override
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.a0((acc) obj);
    }
}
