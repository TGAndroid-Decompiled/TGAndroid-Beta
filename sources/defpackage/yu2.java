package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
public final class yu2 {
    public final String a;
    public final Set b;
    public final Set c;
    public final byte d;
    public final boolean e;
    public final mv2 f;
    public final Set g;

    public yu2(String str, Set set, Set set2, int i, int i2, mv2 mv2Var, Set set3) {
        this.a = str;
        this.b = DesugarCollections.unmodifiableSet(set);
        this.c = DesugarCollections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = mv2Var;
        this.g = DesugarCollections.unmodifiableSet(set3);
    }

    public static xu2 a(ei9 ei9Var) {
        return new xu2(ei9Var, new ei9[0]);
    }

    public static xu2 b(Class cls) {
        return new xu2(cls, new Class[0]);
    }

    public static yu2 c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(ei9.a(cls));
        for (Class cls2 : clsArr) {
            clf.a(cls2, "Null interface");
            hashSet.add(ei9.a(cls2));
        }
        return new yu2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new wu2(obj, (byte) 0), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + ((int) this.d) + ", type=" + (this.e ? 1 : 0) + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
