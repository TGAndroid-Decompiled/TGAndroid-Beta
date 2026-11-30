package defpackage;

import java.util.Date;
import java.util.HashMap;
public final class zy5 implements y34 {
    public static final wy5 e = new wy5((byte) 0);
    public static final xy5 f = new wgc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((xgc) obj2).b((String) obj);
                    return;
                default:
                    ((xgc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final xy5 h = new wgc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((xgc) obj2).b((String) obj);
                    return;
                default:
                    ((xgc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final yy5 n = new Object();
    public final HashMap a;
    public final HashMap b;
    public final wy5 c;
    public boolean d;

    public zy5() {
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
    public final y34 a(Class cls, cu7 cu7Var) {
        this.a.put(cls, cu7Var);
        this.b.remove(cls);
        return this;
    }
}
