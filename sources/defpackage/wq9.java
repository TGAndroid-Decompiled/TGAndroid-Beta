package defpackage;

import android.view.animation.Interpolator;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class wq9 implements Iterable {
    public final yi6 a;

    public wq9(vq9 vq9Var, Interpolator interpolator, long j) {
        this.a = new yi6(new bb4(this, vq9Var, false, (byte) 26), interpolator, j);
    }

    public final void f(Object obj, boolean z) {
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
