package defpackage;

import android.view.animation.Interpolator;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class zj9 implements Iterable {
    public final ud6 a;

    public zj9(yj9 yj9Var, Interpolator interpolator, long j) {
        this.a = new ud6(new rq4(this, yj9Var, false, (byte) 21), interpolator, j);
    }

    public final void h(Object obj, boolean z) {
        List list;
        if (obj != null) {
            list = Collections.singletonList(obj);
        } else {
            list = null;
        }
        this.a.m(list, z);
    }

    @Override
    public final Iterator iterator() {
        return this.a.b.iterator();
    }
}
