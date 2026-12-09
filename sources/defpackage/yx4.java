package defpackage;

import java.lang.ref.WeakReference;
public final class yx4 implements ay4 {
    public final WeakReference a;
    public final zx4 b;

    public yx4(WeakReference weakReference, zx4 zx4Var) {
        this.a = weakReference;
        this.b = zx4Var;
    }

    @Override
    public final void a(xx4 xx4Var, int[] iArr) {
        Object obj = this.a.get();
        if (obj == null) {
            by4.a().c(this);
        } else {
            this.b.c(obj, xx4Var, iArr);
        }
    }
}
