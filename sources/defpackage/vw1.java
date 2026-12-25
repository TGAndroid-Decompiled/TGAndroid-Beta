package defpackage;

import android.view.View;
public final class vw1 implements zwc {
    public final byte a;
    public final uub b;
    public final View c;
    public final h01 d;

    public vw1(h01 h01Var, uub uubVar, View view, byte b) {
        this.a = b;
        this.d = h01Var;
        this.b = uubVar;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        nub nubVar = null;
        View view = this.c;
        uub uubVar = this.b;
        h01 h01Var = this.d;
        switch (b) {
            case 0:
                ax1 ax1Var = (ax1) h01Var;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    cn.g3(new bl1(ax1Var, l2, (byte) 24));
                    ax1Var.dismiss();
                    uubVar.Y(null);
                } else {
                    if ((view instanceof mwa) && view.isAttachedToWindow()) {
                        nubVar = pub.b((mwa) view);
                    }
                    uubVar.Y(nubVar);
                }
                cn.g3(runnable);
                return;
            default:
                ndb ndbVar = (ndb) h01Var;
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Long l4 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    cn.g3(new yka(ndbVar, l4, (byte) 28));
                    uubVar.Y(null);
                    nbb nbbVar = ndbVar.a3;
                    if (nbbVar != null) {
                        nbbVar.dismiss();
                        ndbVar.a3 = null;
                    }
                } else {
                    if ((view instanceof mwa) && view.isAttachedToWindow()) {
                        nubVar = pub.b((mwa) view);
                    }
                    uubVar.Y(nubVar);
                }
                cn.g3(runnable2);
                return;
        }
    }
}
