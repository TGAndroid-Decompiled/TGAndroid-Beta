package defpackage;

import java.util.HashMap;
public final class wb4 extends m1a {
    public final HashMap e = new HashMap();

    @Override
    public final j1a h(Object obj) {
        return (j1a) this.e.get(obj);
    }

    @Override
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
