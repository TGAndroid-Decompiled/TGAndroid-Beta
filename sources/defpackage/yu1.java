package defpackage;

import android.view.View;
public final class yu1 implements ofc {
    public final byte a;
    public final seb b;
    public final View c;
    public final my0 d;

    public yu1(my0 my0Var, seb sebVar, View view, byte b) {
        this.a = b;
        this.d = my0Var;
        this.b = sebVar;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        leb lebVar = null;
        View view = this.c;
        seb sebVar = this.b;
        my0 my0Var = this.d;
        switch (b) {
            case 0:
                dv1 dv1Var = (dv1) my0Var;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    hm.c3(new vj1(dv1Var, l2, (byte) 24));
                    dv1Var.dismiss();
                    sebVar.Y(null);
                } else {
                    if ((view instanceof hha) && view.isAttachedToWindow()) {
                        lebVar = neb.b((hha) view);
                    }
                    sebVar.Y(lebVar);
                }
                hm.c3(runnable);
                return;
            default:
                sxa sxaVar = (sxa) my0Var;
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Long l4 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    hm.c3(new naa(sxaVar, l4, (byte) 14));
                    sebVar.Y(null);
                    uva uvaVar = sxaVar.U2;
                    if (uvaVar != null) {
                        uvaVar.dismiss();
                        sxaVar.U2 = null;
                    }
                } else {
                    if ((view instanceof hha) && view.isAttachedToWindow()) {
                        lebVar = neb.b((hha) view);
                    }
                    sebVar.Y(lebVar);
                }
                hm.c3(runnable2);
                return;
        }
    }
}
