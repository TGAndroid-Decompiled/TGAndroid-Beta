package defpackage;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
public final class xpc extends cl5 {
    public static xpc H;
    public static final pl2 I = new pl2((byte) 29);
    public final Application G;

    public xpc(Application application) {
        super((byte) 29);
        this.G = application;
    }

    @Override
    public final vpc e(Class cls, k43 k43Var) {
        k43Var.getClass();
        if (this.G != null) {
            return h(cls);
        }
        Application application = (Application) k43Var.b(I);
        if (application != null) {
            return j(cls, application);
        }
        if (!bm.class.isAssignableFrom(cls)) {
            return wze.a(cls);
        }
        ih6.i("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override
    public final vpc h(Class cls) {
        Application application = this.G;
        if (application != null) {
            return j(cls, application);
        }
        odc.f("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final vpc j(Class cls, Application application) {
        if (bm.class.isAssignableFrom(cls)) {
            try {
                vpc vpcVar = (vpc) cls.getConstructor(Application.class).newInstance(application);
                vpcVar.getClass();
                return vpcVar;
            } catch (IllegalAccessException e) {
                xw9.f("Cannot create an instance of ", cls, e);
                return null;
            } catch (InstantiationException e2) {
                xw9.f("Cannot create an instance of ", cls, e2);
                return null;
            } catch (NoSuchMethodException e3) {
                xw9.f("Cannot create an instance of ", cls, e3);
                return null;
            } catch (InvocationTargetException e4) {
                xw9.f("Cannot create an instance of ", cls, e4);
                return null;
            }
        }
        return wze.a(cls);
    }
}
