package defpackage;

import android.view.View;
public final class x0 implements cxc {
    public final byte a;
    public final Object b;
    public final Object c;

    public x0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    private final void b(Object obj) {
        dg2 dg2Var = (dg2) this.b;
        wx1 wx1Var = ((gx1) this.c).a;
        if (((Boolean) obj).booleanValue()) {
            for (int i = 0; i < wx1Var.E0.getChildCount(); i++) {
                View childAt = wx1Var.E0.getChildAt(i);
                if (childAt instanceof dg2) {
                    dg2 dg2Var2 = (dg2) childAt;
                    if (dg2Var2.getMessageObject() != null && dg2Var2.getMessageObject().A4()) {
                        dg2Var2.a4();
                    }
                }
            }
            return;
        }
        if (dg2Var.getMessageObject() != null) {
            dg2Var.getMessageObject().u2 = Boolean.FALSE;
        }
        dg2Var.a4();
    }

    @Override
    public final void a(java.lang.Object r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x0.a(java.lang.Object):void");
    }
}
