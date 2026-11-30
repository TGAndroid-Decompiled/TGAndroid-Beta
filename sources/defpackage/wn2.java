package defpackage;

import android.view.View;
import java.io.Serializable;
public final class wn2 implements efc, pg7 {
    public final zn2 a;

    @Override
    public final void a(String str) {
        zn2 zn2Var = this.a;
        zn2Var.getMessagesController().M0(Long.valueOf(-zn2Var.b));
        zn2Var.showDialog(new tn2(zn2Var.getParentActivity(), null, zn2Var.b, new ux1(zn2Var, str, (byte) 9)));
    }

    @Override
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.Z((tac) obj);
    }
}
