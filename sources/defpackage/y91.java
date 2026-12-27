package defpackage;

import android.util.Pair;
import java.util.HashMap;
public final class y91 implements nhe {
    public final z91 a;
    public final Pair b;
    public final Object c;
    public final int d;
    public final Object e;

    public y91(z91 z91Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = z91Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        z91 z91Var = this.a;
        z91Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (z91Var.d == null) {
                z91Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            z91Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (z91Var instanceof jp7) {
                z91Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            z91Var.a(pair, obj5);
            an.h3(new fi((Object) z91Var, (Object) pair, obj5, true, (byte) 2));
            return;
        }
        if (obj2 != null) {
            l.getClass();
            z91Var.g(this.d, this.e, obj2);
            z91Var.a(pair, obj2);
        }
        an.h3(new fi((Object) z91Var, (Object) pair, obj2, true, (byte) 2));
    }
}
