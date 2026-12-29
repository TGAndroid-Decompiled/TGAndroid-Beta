package defpackage;

import android.view.animation.Interpolator;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class wk9 implements Iterable {
    public final ae6 a;

    public wk9(vk9 vk9Var, Interpolator interpolator, long j) {
        this.a = new ae6(new uk9(this, vk9Var, (byte) 0), interpolator, j);
    }

    public final void c(Object obj, boolean z) {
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
