package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
public final class yrc extends zl5 {
    public static yrc H;
    public static final bm2 I = new bm2((byte) 29);
    public final Application G;

    public yrc(Application application) {
        super((byte) 29);
        this.G = application;
    }

    @Override
    public final wrc e(Class cls, x43 x43Var) {
        x43Var.getClass();
        if (this.G != null) {
            return g(cls);
        }
        Application application = (Application) x43Var.b(I);
        if (application != null) {
            return i(cls, application);
        }
        if (!cm.class.isAssignableFrom(cls)) {
            return d2f.a(cls);
        }
        gi6.j("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override
    public final wrc g(Class cls) {
        Application application = this.G;
        if (application != null) {
            return i(cls, application);
        }
        nfc.g("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final wrc i(Class cls, Application application) {
        if (cm.class.isAssignableFrom(cls)) {
            try {
                wrc wrcVar = (wrc) cls.getConstructor(Application.class).newInstance(application);
                wrcVar.getClass();
                return wrcVar;
            } catch (IllegalAccessException e) {
                gy9.d("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                gy9.d("Cannot create an instance of ", cls, e2);
                return null;
            } catch (NoSuchMethodException e3) {
                gy9.d("Cannot create an instance of ", cls, e3);
                return null;
            } catch (InvocationTargetException e4) {
                gy9.d("Cannot create an instance of ", cls, e4);
                return null;
            }
        }
        return d2f.a(cls);
    }
}
