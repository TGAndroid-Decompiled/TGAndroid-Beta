package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
public final class w2a implements dsc {
    public final Application a;
    public final csc b;
    public final Bundle c;
    public final s96 d;
    public final op e;

    public w2a(Application application, v2a v2aVar, Bundle bundle) {
        csc cscVar;
        this.e = v2aVar.g();
        this.d = v2aVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            cscVar = csc.H;
            if (cscVar == null) {
                cscVar = new csc(application);
                csc.H = cscVar;
            }
        } else {
            cscVar = new csc(null);
        }
        this.b = cscVar;
    }

    @Override
    public final asc e(Class cls, x43 x43Var) {
        Constructor a;
        asc b;
        AutoCloseable autoCloseable;
        Application application;
        Constructor a2;
        x43Var.getClass();
        String str = (String) x43Var.b(cff.e);
        if (str != null) {
            if (x43Var.b(qsd.a) != null && x43Var.b(qsd.b) != null) {
                Application application2 = (Application) x43Var.b(csc.I);
                boolean isAssignableFrom = cm.class.isAssignableFrom(cls);
                if (isAssignableFrom && application2 != null) {
                    a2 = x2a.a(cls, x2a.a);
                } else {
                    a2 = x2a.a(cls, x2a.b);
                }
                if (a2 == null) {
                    return this.b.e(cls, x43Var);
                }
                if (isAssignableFrom && application2 != null) {
                    return x2a.b(cls, a2, application2, qsd.a(x43Var));
                }
                return x2a.b(cls, a2, qsd.a(x43Var));
            } else if (this.d != null) {
                s96 s96Var = this.d;
                if (s96Var != null) {
                    boolean isAssignableFrom2 = cm.class.isAssignableFrom(cls);
                    if (isAssignableFrom2 && this.a != null) {
                        a = x2a.a(cls, x2a.a);
                    } else {
                        a = x2a.a(cls, x2a.b);
                    }
                    if (a == null) {
                        if (this.a != null) {
                            return this.b.g(cls);
                        }
                        cm5 cm5Var = cm5.F;
                        if (cm5Var == null) {
                            cm5Var = new cm5((byte) 29);
                            cm5.F = cm5Var;
                        }
                        return cm5Var.g(cls);
                    }
                    op opVar = this.e;
                    opVar.getClass();
                    Bundle bundle = this.c;
                    Bundle c = opVar.c(str);
                    Class[] clsArr = o2a.f;
                    o2a a3 = u9f.a(c, bundle);
                    p2a p2aVar = new p2a(str, a3);
                    p2aVar.a(opVar, s96Var);
                    r96 r96Var = ((ca6) s96Var).b;
                    if (r96Var != r96.b && r96Var.compareTo(r96.d) < 0) {
                        s96Var.a(new xe3(s96Var, opVar, (byte) 1));
                    } else {
                        opVar.g();
                    }
                    if (isAssignableFrom2 && (application = this.a) != null) {
                        b = x2a.b(cls, a, application, a3);
                    } else {
                        b = x2a.b(cls, a, a3);
                    }
                    asc ascVar = b;
                    ascVar.getClass();
                    bsc bscVar = ascVar.a;
                    if (bscVar.d) {
                        bsc.a(p2aVar);
                        return ascVar;
                    }
                    synchronized (bscVar.a) {
                        autoCloseable = (AutoCloseable) bscVar.b.put("androidx.lifecycle.savedstate.vm.tag", p2aVar);
                    }
                    bsc.a(autoCloseable);
                    return ascVar;
                }
                rfc.g("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
                return null;
            } else {
                vrb.b("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
                return null;
            }
        }
        vrb.b("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        return null;
    }

    @Override
    public final asc f(uk2 uk2Var, x43 x43Var) {
        return n4c.a(this, uk2Var, x43Var);
    }
}
