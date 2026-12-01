package defpackage;

import java.util.Date;
import java.util.HashMap;
public final class xz5 implements v44 {
    public static final uz5 e = new uz5((byte) 0);
    public static final vz5 f = new bic() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((cic) obj2).b((String) obj);
                    return;
                default:
                    ((cic) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final vz5 h = new bic() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((cic) obj2).b((String) obj);
                    return;
                default:
                    ((cic) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final wz5 n = new Object();
    public final HashMap a;
    public final HashMap b;
    public final uz5 c;
    public boolean d;

    public xz5() {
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
    public final v44 a(Class cls, gv7 gv7Var) {
        this.a.put(cls, gv7Var);
        this.b.remove(cls);
        return this;
    }
}
