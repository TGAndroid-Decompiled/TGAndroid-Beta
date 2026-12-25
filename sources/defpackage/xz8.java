package defpackage;
public abstract class xz8 implements rz8 {
    public static final tz8 a;
    public static final xz8[] b;

    static {
        tz8 tz8Var = new tz8();
        a = tz8Var;
        b = new xz8[]{tz8Var, new xz8() {
            @Override
            public final boolean apply(Object obj) {
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new xz8() {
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
        }, new xz8() {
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

    public static xz8 valueOf(String str) {
        return (xz8) Enum.valueOf(xz8.class, str);
    }

    public static xz8[] values() {
        return (xz8[]) b.clone();
    }
}
