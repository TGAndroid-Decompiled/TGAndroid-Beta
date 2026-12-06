package defpackage;

import android.view.animation.Interpolator;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class xh9 implements Iterable {
    public final pb6 a;

    public xh9(wh9 wh9Var, Interpolator interpolator, long j) {
        this.a = new pb6(new xp4(this, wh9Var, false, (byte) 21), interpolator, j);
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
