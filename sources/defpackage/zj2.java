package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public final class zj2 implements xj2, k16, i16 {
    public static final Map b;
    public final Class a;

    static {
        int i = 0;
        List b2 = kn2.b(tu4.class, vu4.class, jv4.class, lv4.class, mv4.class, nv4.class, ov4.class, pv4.class, qv4.class, rv4.class, uu4.class, wu4.class, xu4.class, yu4.class, zu4.class, av4.class, bv4.class, cv4.class, dv4.class, ev4.class, gv4.class, hv4.class, iv4.class);
        ArrayList arrayList = new ArrayList(ln2.c(b2, 10));
        for (Object obj : b2) {
            int i2 = i + 1;
            if (i >= 0) {
                arrayList.add(new y38((Class) obj, Integer.valueOf(i)));
                i = i2;
            } else {
                throw new ArithmeticException("Index overflow has happened.");
            }
        }
        b = fp6.e(arrayList);
    }

    public zj2(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    @Override
    public final Class a() {
        return this.a;
    }

    public final String b() {
        String b2;
        Class cls = this.a;
        cls.getClass();
        String str = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (cls.isLocalClass()) {
            String simpleName = cls.getSimpleName();
            Method enclosingMethod = cls.getEnclosingMethod();
            if (enclosingMethod != null) {
                return nkb.j(simpleName, enclosingMethod.getName() + '$', simpleName);
            }
            Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
            if (enclosingConstructor != null) {
                return nkb.j(simpleName, enclosingConstructor.getName() + '$', simpleName);
            }
            int g = nkb.g(simpleName, '$', 0, 6);
            if (g == -1) {
                return simpleName;
            }
            return simpleName.substring(g + 1, simpleName.length());
        } else if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (b2 = i4e.b(componentType.getName())) != null) {
                str = b2.concat("Array");
            }
            if (str == null) {
                return "Array";
            }
            return str;
        } else {
            String b3 = i4e.b(cls.getName());
            if (b3 == null) {
                return cls.getSimpleName();
            }
            return b3;
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof zj2) && aze.a(this).equals(aze.a((zj2) obj))) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return aze.a(this).hashCode();
    }

    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}
