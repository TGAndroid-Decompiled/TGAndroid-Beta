package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
public final class zaa implements j3d {
    public final Application a;
    public final i3d b;
    public final Bundle c;
    public final cg6 d;
    public final pq e;

    public zaa(Application application, yaa yaaVar, Bundle bundle) {
        i3d i3dVar;
        this.e = yaaVar.g();
        this.d = yaaVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            i3dVar = i3d.d;
            if (i3dVar == null) {
                i3dVar = new i3d(application);
                i3d.d = i3dVar;
            }
        } else {
            i3dVar = new i3d(null);
        }
        this.b = i3dVar;
    }

    @Override
    public final g3d h(Class cls, d73 d73Var) {
        Constructor a;
        g3d b;
        AutoCloseable autoCloseable;
        Application application;
        Constructor a2;
        d73Var.getClass();
        String str = (String) d73Var.b(twf.e);
        if (str != null) {
            if (d73Var.b(h4e.a) != null && d73Var.b(h4e.b) != null) {
                Application application2 = (Application) d73Var.b(i3d.e);
                boolean isAssignableFrom = dn.class.isAssignableFrom(cls);
                if (isAssignableFrom && application2 != null) {
                    a2 = aba.a(cls, aba.a);
                } else {
                    a2 = aba.a(cls, aba.b);
                }
                if (a2 == null) {
                    return this.b.h(cls, d73Var);
                }
                if (isAssignableFrom && application2 != null) {
                    return aba.b(cls, a2, application2, h4e.a(d73Var));
                }
                return aba.b(cls, a2, h4e.a(d73Var));
            } else if (this.d != null) {
                cg6 cg6Var = this.d;
                if (cg6Var != null) {
                    boolean isAssignableFrom2 = dn.class.isAssignableFrom(cls);
                    if (isAssignableFrom2 && this.a != null) {
                        a = aba.a(cls, aba.a);
                    } else {
                        a = aba.a(cls, aba.b);
                    }
                    if (a == null) {
                        if (this.a != null) {
                            return this.b.a(cls);
                        }
                        k3d k3dVar = k3d.b;
                        if (k3dVar == null) {
                            k3dVar = new k3d((byte) 0);
                            k3d.b = k3dVar;
                        }
                        return k3dVar.a(cls);
                    }
                    pq pqVar = this.e;
                    pqVar.getClass();
                    Bundle bundle = this.c;
                    Bundle c = pqVar.c(str);
                    Class[] clsArr = raa.f;
                    raa a3 = rlf.a(c, bundle);
                    saa saaVar = new saa(str, a3);
                    saaVar.a(pqVar, cg6Var);
                    bg6 bg6Var = ((mg6) cg6Var).b;
                    if (bg6Var != bg6.b && bg6Var.compareTo(bg6.d) < 0) {
                        cg6Var.a(new th3(cg6Var, pqVar, (byte) 1));
                    } else {
                        pqVar.g();
                    }
                    if (isAssignableFrom2 && (application = this.a) != null) {
                        b = aba.b(cls, a, application, a3);
                    } else {
                        b = aba.b(cls, a, a3);
                    }
                    g3d g3dVar = b;
                    g3dVar.getClass();
                    h3d h3dVar = g3dVar.a;
                    if (h3dVar.d) {
                        h3d.a(saaVar);
                        return g3dVar;
                    }
                    synchronized (h3dVar.a) {
                        autoCloseable = (AutoCloseable) h3dVar.b.put("androidx.lifecycle.savedstate.vm.tag", saaVar);
                    }
                    h3d.a(autoCloseable);
                    return g3dVar;
                }
                bid.c("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
                return null;
            } else {
                qac.g("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
                return null;
            }
        }
        qac.g("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        return null;
    }

    @Override
    public final g3d t(ym2 ym2Var, d73 d73Var) {
        return bxb.a(this, ym2Var, d73Var);
    }
}
