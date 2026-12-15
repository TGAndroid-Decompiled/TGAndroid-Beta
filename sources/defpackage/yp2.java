package defpackage;

import android.view.View;
import java.io.Serializable;
public final class yp2 implements xmc, yl7 {
    public final bq2 a;

    @Override
    public final void a(String str) {
        bq2 bq2Var = this.a;
        bq2Var.getMessagesController().M0(Long.valueOf(-bq2Var.b));
        bq2Var.showDialog(new vp2(bq2Var.getParentActivity(), null, bq2Var.b, new ux1(bq2Var, str, (byte) 10)));
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.c0((iic) obj);
    }
}
