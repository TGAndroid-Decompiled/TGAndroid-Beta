package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
public final class yx9 implements oqf {
    public final Application a;
    public final nqf b;
    public final Bundle c;
    public final o66 d;
    public final cq e;

    public yx9(Application application, xx9 xx9Var, Bundle bundle) {
        nqf nqfVar;
        this.e = xx9Var.g();
        this.d = xx9Var.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            nqfVar = nqf.d;
            if (nqfVar == null) {
                nqfVar = new nqf(application);
                nqf.d = nqfVar;
            }
        } else {
            nqfVar = new nqf(null);
        }
        this.b = nqfVar;
    }

    @Override
    public final kqf I(ti2 ti2Var, m23 m23Var) {
        return loa.a(this, ti2Var, m23Var);
    }

    @Override
    public final kqf y(Class cls, m23 m23Var) {
        Constructor a;
        kqf b;
        AutoCloseable autoCloseable;
        Application application;
        Constructor a2;
        m23Var.getClass();
        String str = (String) m23Var.b(wii.e);
        if (str != null) {
            if (m23Var.b(pqg.a) != null && m23Var.b(pqg.b) != null) {
                Application application2 = (Application) m23Var.b(nqf.e);
                boolean isAssignableFrom = qm.class.isAssignableFrom(cls);
                if (isAssignableFrom && application2 != null) {
                    a2 = zx9.a(cls, zx9.a);
                } else {
                    a2 = zx9.a(cls, zx9.b);
                }
                if (a2 == null) {
                    return this.b.y(cls, m23Var);
                }
                if (isAssignableFrom && application2 != null) {
                    return zx9.b(cls, a2, application2, pqg.a(m23Var));
                }
                return zx9.b(cls, a2, pqg.a(m23Var));
            } else if (this.d != null) {
                o66 o66Var = this.d;
                if (o66Var != null) {
                    boolean isAssignableFrom2 = qm.class.isAssignableFrom(cls);
                    if (isAssignableFrom2 && this.a != null) {
                        a = zx9.a(cls, zx9.a);
                    } else {
                        a = zx9.a(cls, zx9.b);
                    }
                    if (a == null) {
                        if (this.a != null) {
                            return this.b.a(cls);
                        }
                        pqf pqfVar = pqf.b;
                        if (pqfVar == null) {
                            pqfVar = new pqf((byte) 0);
                            pqf.b = pqfVar;
                        }
                        return pqfVar.a(cls);
                    }
                    cq cqVar = this.e;
                    cqVar.getClass();
                    Bundle bundle = this.c;
                    Bundle c = cqVar.c(str);
                    Class[] clsArr = qx9.f;
                    qx9 a3 = s8i.a(c, bundle);
                    rx9 rx9Var = new rx9(str, a3);
                    rx9Var.a(cqVar, o66Var);
                    n66 n66Var = ((y66) o66Var).b;
                    if (n66Var != n66.b && n66Var.compareTo(n66.d) < 0) {
                        o66Var.a(new cd3(o66Var, cqVar, (byte) 1));
                    } else {
                        cqVar.g();
                    }
                    if (isAssignableFrom2 && (application = this.a) != null) {
                        b = zx9.b(cls, a, application, a3);
                    } else {
                        b = zx9.b(cls, a, a3);
                    }
                    kqf kqfVar = b;
                    kqfVar.getClass();
                    lqf lqfVar = kqfVar.a;
                    if (lqfVar.d) {
                        lqf.a(rx9Var);
                        return kqfVar;
                    }
                    synchronized (lqfVar.a) {
                        autoCloseable = (AutoCloseable) lqfVar.b.put("androidx.lifecycle.savedstate.vm.tag", rx9Var);
                    }
                    lqf.a(autoCloseable);
                    return kqfVar;
                }
                w7g.c("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
                return null;
            } else {
                une.b("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
                return null;
            }
        }
        une.b("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        return null;
    }
}
