package defpackage;

import java.util.Date;
import java.util.HashMap;
public final class wx5 implements v34 {
    public static final tx5 e = new tx5((byte) 0);
    public static final ux5 f = new pfc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((qfc) obj2).b((String) obj);
                    return;
                default:
                    ((qfc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final ux5 h = new pfc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((qfc) obj2).b((String) obj);
                    return;
                default:
                    ((qfc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final vx5 n = new Object();
    public final HashMap a;
    public final HashMap b;
    public final tx5 c;
    public boolean d;

    public wx5() {
        HashMap hashMap = new HashMap();
        this.a = hashMap;
        HashMap hashMap2 = new HashMap();
        this.b = hashMap2;
        this.c = e;
        this.d = false;
        hashMap2.put(String.class, f);
        hashMap.remove(String.class);
        hashMap2.put(Boolean.class, h);
        hashMap.remove(Boolean.class);
        hashMap2.put(Date.class, n);
        hashMap.remove(Date.class);
    }

    @Override
    public final v34 a(Class cls, us7 us7Var) {
        this.a.put(cls, us7Var);
        this.b.remove(cls);
        return this;
    }
}
