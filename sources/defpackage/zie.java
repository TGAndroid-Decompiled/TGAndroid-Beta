package defpackage;

import j$.util.Objects;
import java.util.Comparator;
public abstract class zie {
    public static final Comparator a;

    static {
        Comparator comparator;
        try {
            Object[] enumConstants = Class.forName(zie.class.getName().concat("$UnsafeComparator")).getEnumConstants();
            Objects.requireNonNull(enumConstants);
            comparator = (Comparator) enumConstants[0];
        } catch (Throwable unused) {
            comparator = uie.a;
        }
        a = comparator;
    }
}
