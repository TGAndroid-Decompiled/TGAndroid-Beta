package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
public final class w3a implements lif {
    public final Application a;
    public final kif b;
    public final Bundle c;
    public final z96 d;
    public final aq e;

    public w3a(Application application, v3a v3aVar, Bundle bundle) {
        kif kifVar;
        this.e = v3aVar.g();
        this.d = v3aVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            kifVar = kif.d;
            if (kifVar == null) {
                kifVar = new kif(application);
                kif.d = kifVar;
            }
        } else {
            kifVar = new kif(null);
        }
        this.b = kifVar;
    }

    @Override
    public final hif M0(Class cls, a43 a43Var) {
        Constructor a;
        hif b;
        AutoCloseable autoCloseable;
        Application application;
        Constructor a2;
        a43Var.getClass();
        String str = (String) a43Var.b(jbi.e);
        if (str != null) {
            if (a43Var.b(xig.a) != null && a43Var.b(xig.b) != null) {
                Application application2 = (Application) a43Var.b(kif.e);
                boolean isAssignableFrom = om.class.isAssignableFrom(cls);
                if (isAssignableFrom && application2 != null) {
                    a2 = x3a.a(cls, x3a.a);
                } else {
                    a2 = x3a.a(cls, x3a.b);
                }
                if (a2 == null) {
                    return this.b.M0(cls, a43Var);
                }
                if (isAssignableFrom && application2 != null) {
                    return x3a.b(cls, a2, application2, xig.a(a43Var));
                }
                return x3a.b(cls, a2, xig.a(a43Var));
            } else if (this.d != null) {
                z96 z96Var = this.d;
                if (z96Var != null) {
                    boolean isAssignableFrom2 = om.class.isAssignableFrom(cls);
                    if (isAssignableFrom2 && this.a != null) {
                        a = x3a.a(cls, x3a.a);
                    } else {
                        a = x3a.a(cls, x3a.b);
                    }
                    if (a == null) {
                        if (this.a != null) {
                            return this.b.a(cls);
                        }
                        mif mifVar = mif.b;
                        if (mifVar == null) {
                            mifVar = new mif((byte) 0);
                            mif.b = mifVar;
                        }
                        return mifVar.a(cls);
                    }
                    aq aqVar = this.e;
                    aqVar.getClass();
                    Bundle bundle = this.c;
                    Bundle c = aqVar.c(str);
                    Class[] clsArr = o3a.f;
                    o3a a3 = r0i.a(c, bundle);
                    p3a p3aVar = new p3a(str, a3);
                    p3aVar.a(aqVar, z96Var);
                    y96 y96Var = ((ja6) z96Var).b;
                    if (y96Var != y96.b && y96Var.compareTo(y96.d) < 0) {
                        z96Var.a(new te3(z96Var, aqVar, (byte) 1));
                    } else {
                        aqVar.g();
                    }
                    if (isAssignableFrom2 && (application = this.a) != null) {
                        b = x3a.b(cls, a, application, a3);
                    } else {
                        b = x3a.b(cls, a, a3);
                    }
                    hif hifVar = b;
                    hifVar.getClass();
                    iif iifVar = hifVar.a;
                    if (iifVar.d) {
                        iif.a(p3aVar);
                        return hifVar;
                    }
                    synchronized (iifVar.a) {
                        autoCloseable = (AutoCloseable) iifVar.b.put("androidx.lifecycle.savedstate.vm.tag", p3aVar);
                    }
                    iif.a(autoCloseable);
                    return hifVar;
                }
                xwf.c("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
                return null;
            } else {
                rfe.b("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
                return null;
            }
        }
        rfe.b("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        return null;
    }

    @Override
    public final hif r1(fk2 fk2Var, a43 a43Var) {
        return mob.a(this, fk2Var, a43Var);
    }
}
