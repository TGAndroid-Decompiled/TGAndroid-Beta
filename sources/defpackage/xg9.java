package defpackage;
public abstract class xg9 {
    public static final yg9 a;

    static {
        ?? r0 = 0;
        try {
            r0 = (yg9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (r0 == 0) {
            r0 = new Object();
        }
        a = r0;
    }

    public static ek2 a(Class cls) {
        a.getClass();
        return new ek2(cls);
    }
}
