package defpackage;

import android.view.View;
public final class x0 implements qhe {
    public final byte a;
    public final Object b;
    public final Object c;

    public x0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    private final void b(Object obj) {
        wf2 wf2Var = (wf2) this.b;
        rx1 rx1Var = ((bx1) this.c).a;
        if (((Boolean) obj).booleanValue()) {
            for (int i = 0; i < rx1Var.E0.getChildCount(); i++) {
                View childAt = rx1Var.E0.getChildAt(i);
                if (childAt instanceof wf2) {
                    wf2 wf2Var2 = (wf2) childAt;
                    if (wf2Var2.getMessageObject() != null && wf2Var2.getMessageObject().A4()) {
                        wf2Var2.b4();
                    }
                }
            }
            return;
        }
        if (wf2Var.getMessageObject() != null) {
            wf2Var.getMessageObject().u2 = Boolean.FALSE;
        }
        wf2Var.b4();
    }

    @Override
    public final void a(java.lang.Object r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x0.a(java.lang.Object):void");
    }
}
