package defpackage;

import java.util.Date;
import java.util.HashMap;
public final class wz5 implements u44 {
    public static final tz5 e = new tz5((byte) 0);
    public static final uz5 f = new yhc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((zhc) obj2).b((String) obj);
                    return;
                default:
                    ((zhc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final uz5 h = new yhc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((zhc) obj2).b((String) obj);
                    return;
                default:
                    ((zhc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final vz5 n = new Object();
    public final HashMap a;
    public final HashMap b;
    public final tz5 c;
    public boolean d;

    public wz5() {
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
    public final u44 a(Class cls, dv7 dv7Var) {
        this.a.put(cls, dv7Var);
        this.b.remove(cls);
        return this;
    }
}
