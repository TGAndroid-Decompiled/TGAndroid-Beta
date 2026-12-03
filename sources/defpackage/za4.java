package defpackage;

import java.util.HashMap;
public final class za4 extends yx9 {
    public final HashMap e = new HashMap();

    @Override
    public final vx9 h(Object obj) {
        return (vx9) this.e.get(obj);
    }

    @Override
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
