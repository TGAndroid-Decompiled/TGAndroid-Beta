package defpackage;
public abstract class x1i {
    public static kqf a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (kqf) newInstance;
        } catch (IllegalAccessException e) {
            gp9.c("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            gp9.c("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            gp9.c("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
