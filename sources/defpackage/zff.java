package defpackage;
public abstract class zff {
    public static r4d a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (r4d) newInstance;
        } catch (IllegalAccessException e) {
            ov9.c("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            ov9.c("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            ov9.c("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
