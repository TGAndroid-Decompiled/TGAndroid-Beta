package defpackage;
public abstract class wze {
    public static vpc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (vpc) newInstance;
        } catch (IllegalAccessException e) {
            xw9.f("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            xw9.f("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            xw9.f("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
