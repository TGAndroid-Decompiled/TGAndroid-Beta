package defpackage;

import java.util.HashMap;
public final class ya4 extends xx9 {
    public final HashMap e = new HashMap();

    @Override
    public final ux9 h(Object obj) {
        return (ux9) this.e.get(obj);
    }

    @Override
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
