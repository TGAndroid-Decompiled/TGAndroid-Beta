package defpackage;

import android.view.View;
import java.io.Serializable;
public final class wp2 implements aqc, cn7 {
    public final zp2 a;

    @Override
    public final void a(String str) {
        zp2 zp2Var = this.a;
        zp2Var.getMessagesController().M0(Long.valueOf(-zp2Var.b));
        zp2Var.showDialog(new tp2(zp2Var.getParentActivity(), null, zp2Var.b, new nx1(zp2Var, str, (byte) 10)));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.b0((ykc) obj);
    }
}
