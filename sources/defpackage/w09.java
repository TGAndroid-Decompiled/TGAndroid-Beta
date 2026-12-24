package defpackage;
public abstract class w09 implements q09 {
    public static final s09 a;
    public static final w09[] b;

    static {
        s09 s09Var = new s09();
        a = s09Var;
        b = new w09[]{s09Var, new w09() {
            @Override
            public final boolean apply(Object obj) {
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new w09() {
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
        }, new w09() {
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

    public static w09 valueOf(String str) {
        return (w09) Enum.valueOf(w09.class, str);
    }

    public static w09[] values() {
        return (w09[]) b.clone();
    }
}
