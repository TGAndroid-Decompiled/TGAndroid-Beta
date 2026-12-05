package defpackage;

import java.util.HashMap;
public final class ya4 extends fz9 {
    public final HashMap e = new HashMap();

    @Override
    public final cz9 h(Object obj) {
        return (cz9) this.e.get(obj);
    }

    @Override
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
