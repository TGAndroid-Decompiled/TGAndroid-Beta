package defpackage;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;
public final class yd4 {
    public final String a;
    public final Map b;

    public yd4(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public static e27 a(String str) {
        return new e27(str);
    }

    public static yd4 c(String str) {
        return new yd4(str, Collections.EMPTY_MAP);
    }

    public final Annotation b(Class cls) {
        return (Annotation) this.b.get(cls);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof yd4) {
                yd4 yd4Var = (yd4) obj;
                if (this.a.equals(yd4Var.a) && this.b.equals(yd4Var.b)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.a + ", properties=" + this.b.values() + "}";
    }
}
