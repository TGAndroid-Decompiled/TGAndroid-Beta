package defpackage;

import java.lang.ref.WeakReference;
public final class zw4 implements bx4 {
    public final WeakReference a;
    public final ax4 b;

    public zw4(WeakReference weakReference, ax4 ax4Var) {
        this.a = weakReference;
        this.b = ax4Var;
    }

    @Override
    public final void a(yw4 yw4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            cx4.a().c(this);
        } else {
            this.b.b(obj, yw4Var, iArr);
        }
    }
}
