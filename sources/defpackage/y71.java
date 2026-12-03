package defpackage;

import android.util.Pair;
import java.util.HashMap;
public final class y71 implements mic {
    public final z71 a;
    public final Pair b;
    public final Object c;
    public final int d;
    public final Object e;

    public y71(z71 z71Var, Pair pair, Object obj, int i, Object obj2) {
        this.a = z71Var;
        this.b = pair;
        this.c = obj;
        this.d = i;
        this.e = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        Boolean bool = (Boolean) obj;
        Long l = (Long) obj3;
        z71 z71Var = this.a;
        z71Var.getClass();
        boolean booleanValue = ((Boolean) obj4).booleanValue();
        Pair pair = this.b;
        if (booleanValue) {
            if (z71Var.d == null) {
                z71Var.d = new HashMap();
            }
            long currentTimeMillis = System.currentTimeMillis();
            z71Var.d.put(pair, Long.valueOf(currentTimeMillis));
            if (z71Var instanceof yf7) {
                z71Var.h(pair.hashCode(), currentTimeMillis);
            }
        }
        if (bool.booleanValue()) {
            Object obj5 = this.c;
            z71Var.a(pair, obj5);
            ol.d3(new sg((Object) z71Var, (Object) pair, obj5, true, (byte) 2));
            return;
        }
        if (obj2 != null) {
            l.getClass();
            z71Var.g(this.d, this.e, obj2);
            z71Var.a(pair, obj2);
        }
        ol.d3(new sg((Object) z71Var, (Object) pair, obj2, true, (byte) 2));
    }
}
