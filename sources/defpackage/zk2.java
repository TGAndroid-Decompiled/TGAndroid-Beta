package defpackage;

import android.view.View;
import java.io.Serializable;
public final class zk2 implements we, iyc {
    public final byte a;
    public final dl2 b;

    public zk2(dl2 dl2Var, byte b) {
        this.a = b;
        this.b = dl2Var;
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.b.l0((htc) obj, (View) obj2);
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        dl2 dl2Var = this.b;
        switch (b) {
            case 0:
                dl2Var.m0();
                return;
            case 1:
                dl2Var.finishFragment();
                return;
            default:
                dl2Var.m0();
                return;
        }
    }
}
