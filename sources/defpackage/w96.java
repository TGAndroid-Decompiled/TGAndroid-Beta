package defpackage;

import java.util.Date;
import java.util.HashMap;
public final class w96 implements oa4 {
    public static final t96 e = new t96((byte) 0);
    public static final u96 f = new tyc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((uyc) obj2).b((String) obj);
                    return;
                default:
                    ((uyc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final u96 h = new tyc() {
        @Override
        public final void a(Object obj, Object obj2) {
            switch (r1) {
                case 0:
                    ((uyc) obj2).b((String) obj);
                    return;
                default:
                    ((uyc) obj2).c(((Boolean) obj).booleanValue());
                    return;
            }
        }
    };
    public static final v96 n = new Object();
    public final HashMap a;
    public final HashMap b;
    public final t96 c;
    public boolean d;

    public w96() {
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
    public final oa4 c(Class cls, y68 y68Var) {
        this.a.put(cls, y68Var);
        this.b.remove(cls);
        return this;
    }
}
