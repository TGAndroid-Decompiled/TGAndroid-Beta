package defpackage;

import android.view.View;
public final class x0 implements kyc {
    public final byte a;
    public final Object b;
    public final Object c;

    public x0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    private final void b(Object obj) {
        eg2 eg2Var = (eg2) this.b;
        yx1 yx1Var = ((ix1) this.c).a;
        if (((Boolean) obj).booleanValue()) {
            for (int i = 0; i < yx1Var.E0.getChildCount(); i++) {
                View childAt = yx1Var.E0.getChildAt(i);
                if (childAt instanceof eg2) {
                    eg2 eg2Var2 = (eg2) childAt;
                    if (eg2Var2.getMessageObject() != null && eg2Var2.getMessageObject().A4()) {
                        eg2Var2.a4();
                    }
                }
            }
            return;
        }
        if (eg2Var.getMessageObject() != null) {
            eg2Var.getMessageObject().u2 = Boolean.FALSE;
        }
        eg2Var.a4();
    }

    @Override
    public final void a(java.lang.Object r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x0.a(java.lang.Object):void");
    }
}
