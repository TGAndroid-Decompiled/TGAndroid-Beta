package defpackage;

import java.lang.ref.WeakReference;
public final class wx4 implements yx4 {
    public final WeakReference a;
    public final xx4 b;

    public wx4(WeakReference weakReference, xx4 xx4Var) {
        this.a = weakReference;
        this.b = xx4Var;
    }

    @Override
    public final void a(vx4 vx4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            zx4.a().c(this);
        } else {
            this.b.c(obj, vx4Var, iArr);
        }
    }
}
