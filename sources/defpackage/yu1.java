package defpackage;

import android.view.View;
public final class yu1 implements zpc {
    public final byte a;
    public final xnb b;
    public final View c;
    public final ry0 d;

    public yu1(ry0 ry0Var, xnb xnbVar, View view, byte b) {
        this.a = b;
        this.d = ry0Var;
        this.b = xnbVar;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        rnb rnbVar = null;
        View view = this.c;
        xnb xnbVar = this.b;
        ry0 ry0Var = this.d;
        switch (b) {
            case 0:
                dv1 dv1Var = (dv1) ry0Var;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    bm.g3(new ek1(dv1Var, l2, (byte) 22));
                    dv1Var.dismiss();
                    xnbVar.Y(null);
                } else {
                    if ((view instanceof wpa) && view.isAttachedToWindow()) {
                        rnbVar = tnb.b((wpa) view);
                    }
                    xnbVar.Y(rnbVar);
                }
                bm.g3(runnable);
                return;
            default:
                o6b o6bVar = (o6b) ry0Var;
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Long l4 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    bm.g3(new qma(o6bVar, l4, (byte) 17));
                    xnbVar.Y(null);
                    p4b p4bVar = o6bVar.X2;
                    if (p4bVar != null) {
                        p4bVar.dismiss();
                        o6bVar.X2 = null;
                    }
                } else {
                    if ((view instanceof wpa) && view.isAttachedToWindow()) {
                        rnbVar = tnb.b((wpa) view);
                    }
                    xnbVar.Y(rnbVar);
                }
                bm.g3(runnable2);
                return;
        }
    }
}
