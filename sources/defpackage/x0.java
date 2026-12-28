package defpackage;

import android.view.View;
public final class x0 implements d8f {
    public final byte a;
    public final Object b;
    public final Object c;

    public x0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    private final void b(Object obj) {
        od2 od2Var = (od2) this.b;
        yv1 yv1Var = ((kv1) this.c).a;
        if (((Boolean) obj).booleanValue()) {
            for (int i = 0; i < yv1Var.E0.getChildCount(); i++) {
                View childAt = yv1Var.E0.getChildAt(i);
                if (childAt instanceof od2) {
                    od2 od2Var2 = (od2) childAt;
                    if (od2Var2.getMessageObject() != null && od2Var2.getMessageObject().B4()) {
                        od2Var2.b4();
                    }
                }
            }
            return;
        }
        if (od2Var.getMessageObject() != null) {
            od2Var.getMessageObject().u2 = Boolean.FALSE;
        }
        od2Var.b4();
    }

    @Override
    public final void a(java.lang.Object r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x0.a(java.lang.Object):void");
    }
}
