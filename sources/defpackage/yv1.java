package defpackage;

import android.view.View;
public final class yv1 implements vvc {
    public final byte a;
    public final qtb b;
    public final View c;
    public final jz0 d;

    public yv1(jz0 jz0Var, qtb qtbVar, View view, byte b) {
        this.a = b;
        this.d = jz0Var;
        this.b = qtbVar;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        ktb ktbVar = null;
        View view = this.c;
        qtb qtbVar = this.b;
        jz0 jz0Var = this.d;
        switch (b) {
            case 0:
                dw1 dw1Var = (dw1) jz0Var;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    cm.f3(new bl1(dw1Var, l2, (byte) 23));
                    dw1Var.dismiss();
                    qtbVar.Y(null);
                } else {
                    if ((view instanceof xva) && view.isAttachedToWindow()) {
                        ktbVar = mtb.b((xva) view);
                    }
                    qtbVar.Y(ktbVar);
                }
                cm.f3(runnable);
                return;
            default:
                pcb pcbVar = (pcb) jz0Var;
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Long l4 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    cm.f3(new gka(pcbVar, l4, (byte) 23));
                    qtbVar.Y(null);
                    pab pabVar = pcbVar.Y2;
                    if (pabVar != null) {
                        pabVar.dismiss();
                        pcbVar.Y2 = null;
                    }
                } else {
                    if ((view instanceof xva) && view.isAttachedToWindow()) {
                        ktbVar = mtb.b((xva) view);
                    }
                    qtbVar.Y(ktbVar);
                }
                cm.f3(runnable2);
                return;
        }
    }
}
