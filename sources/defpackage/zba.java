package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
public final class zba implements u4d {
    public final Application a;
    public final t4d b;
    public final Bundle c;
    public final fg6 d;
    public final pq e;

    public zba(Application application, yba ybaVar, Bundle bundle) {
        t4d t4dVar;
        this.e = ybaVar.g();
        this.d = ybaVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            t4dVar = t4d.d;
            if (t4dVar == null) {
                t4dVar = new t4d(application);
                t4d.d = t4dVar;
            }
        } else {
            t4dVar = new t4d(null);
        }
        this.b = t4dVar;
    }

    @Override
    public final r4d h(Class cls, f73 f73Var) {
        Constructor a;
        r4d b;
        AutoCloseable autoCloseable;
        Application application;
        Constructor a2;
        f73Var.getClass();
        String str = (String) f73Var.b(cyf.e);
        if (str != null) {
            if (f73Var.b(p5e.a) != null && f73Var.b(p5e.b) != null) {
                Application application2 = (Application) f73Var.b(t4d.e);
                boolean isAssignableFrom = dn.class.isAssignableFrom(cls);
                if (isAssignableFrom && application2 != null) {
                    a2 = aca.a(cls, aca.a);
                } else {
                    a2 = aca.a(cls, aca.b);
                }
                if (a2 == null) {
                    return this.b.h(cls, f73Var);
                }
                if (isAssignableFrom && application2 != null) {
                    return aca.b(cls, a2, application2, p5e.a(f73Var));
                }
                return aca.b(cls, a2, p5e.a(f73Var));
            } else if (this.d != null) {
                fg6 fg6Var = this.d;
                if (fg6Var != null) {
                    boolean isAssignableFrom2 = dn.class.isAssignableFrom(cls);
                    if (isAssignableFrom2 && this.a != null) {
                        a = aca.a(cls, aca.a);
                    } else {
                        a = aca.a(cls, aca.b);
                    }
                    if (a == null) {
                        if (this.a != null) {
                            return this.b.a(cls);
                        }
                        v4d v4dVar = v4d.b;
                        if (v4dVar == null) {
                            v4dVar = new v4d((byte) 0);
                            v4d.b = v4dVar;
                        }
                        return v4dVar.a(cls);
                    }
                    pq pqVar = this.e;
                    pqVar.getClass();
                    Bundle bundle = this.c;
                    Bundle c = pqVar.c(str);
                    Class[] clsArr = rba.f;
                    rba a3 = ymf.a(c, bundle);
                    sba sbaVar = new sba(str, a3);
                    sbaVar.a(pqVar, fg6Var);
                    eg6 eg6Var = ((pg6) fg6Var).b;
                    if (eg6Var != eg6.b && eg6Var.compareTo(eg6.d) < 0) {
                        fg6Var.a(new vh3(fg6Var, pqVar, (byte) 1));
                    } else {
                        pqVar.g();
                    }
                    if (isAssignableFrom2 && (application = this.a) != null) {
                        b = aca.b(cls, a, application, a3);
                    } else {
                        b = aca.b(cls, a, a3);
                    }
                    r4d r4dVar = b;
                    r4dVar.getClass();
                    s4d s4dVar = r4dVar.a;
                    if (s4dVar.d) {
                        s4d.a(sbaVar);
                        return r4dVar;
                    }
                    synchronized (s4dVar.a) {
                        autoCloseable = (AutoCloseable) s4dVar.b.put("androidx.lifecycle.savedstate.vm.tag", sbaVar);
                    }
                    s4d.a(autoCloseable);
                    return r4dVar;
                }
                yid.d("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
                return null;
            } else {
                w5c.h("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
                return null;
            }
        }
        w5c.h("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        return null;
    }

    @Override
    public final r4d t(an2 an2Var, f73 f73Var) {
        return xyb.a(this, an2Var, f73Var);
    }
}
