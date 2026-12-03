package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
public final class wr2 {
    public final String a;
    public final Set b;
    public final Set c;
    public final byte d;
    public final boolean e;
    public final ks2 f;
    public final Set g;

    public wr2(String str, Set set, Set set2, int i, int i2, ks2 ks2Var, Set set3) {
        this.a = str;
        this.b = DesugarCollections.unmodifiableSet(set);
        this.c = DesugarCollections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = ks2Var;
        this.g = DesugarCollections.unmodifiableSet(set3);
    }

    public static vr2 a(t59 t59Var) {
        return new vr2(t59Var, new t59[0]);
    }

    public static vr2 b(Class cls) {
        return new vr2(cls, new Class[0]);
    }

    public static wr2 c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(t59.a(cls));
        for (Class cls2 : clsArr) {
            w2f.a(cls2, "Null interface");
            hashSet.add(t59.a(cls2));
        }
        return new wr2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new ur2(obj, (byte) 0), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + ((int) this.d) + ", type=" + (this.e ? 1 : 0) + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
