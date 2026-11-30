package defpackage;
public abstract class xl8 implements rl8 {
    public static final tl8 a;
    public static final xl8[] b;

    static {
        tl8 tl8Var = new tl8();
        a = tl8Var;
        b = new xl8[]{tl8Var, new xl8() {
            @Override
            public final boolean apply(Object obj) {
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new xl8() {
            @Override
            public final boolean apply(Object obj) {
                if (obj == null) {
                    return true;
                }
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new xl8() {
            @Override
            public final boolean apply(Object obj) {
                if (obj != null) {
                    return true;
                }
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static xl8 valueOf(String str) {
        return (xl8) Enum.valueOf(xl8.class, str);
    }

    public static xl8[] values() {
        return (xl8[]) b.clone();
    }
}
