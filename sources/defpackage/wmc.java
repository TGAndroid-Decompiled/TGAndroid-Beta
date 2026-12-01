package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
public final class wmc extends pi5 {
    public static wmc H;
    public static final tk2 I = new tk2((byte) 29);
    public final Application G;

    public wmc(Application application) {
        super((byte) 29);
        this.G = application;
    }

    @Override
    public final umc c(Class cls, i33 i33Var) {
        i33Var.getClass();
        if (this.G != null) {
            return i(cls);
        }
        Application application = (Application) i33Var.b(I);
        if (application != null) {
            return k(cls, application);
        }
        if (!hl.class.isAssignableFrom(cls)) {
            return qwe.a(cls);
        }
        te6.i("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override
    public final umc i(Class cls) {
        Application application = this.G;
        if (application != null) {
            return k(cls, application);
        }
        nic.f("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final umc k(Class cls, Application application) {
        if (hl.class.isAssignableFrom(cls)) {
            try {
                umc umcVar = (umc) cls.getConstructor(Application.class).newInstance(application);
                umcVar.getClass();
                return umcVar;
            } catch (IllegalAccessException e) {
                ew9.g("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                ew9.g("Cannot create an instance of ", cls, e2);
                return null;
            } catch (NoSuchMethodException e3) {
                ew9.g("Cannot create an instance of ", cls, e3);
                return null;
            } catch (InvocationTargetException e4) {
                ew9.g("Cannot create an instance of ", cls, e4);
                return null;
            }
        }
        return qwe.a(cls);
    }
}
