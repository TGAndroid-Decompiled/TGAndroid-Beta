package defpackage;

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;
public final class y0a implements opc {
    public final Application a;
    public final npc b;
    public final Bundle c;
    public final m76 d;
    public final gp e;

    public y0a(Application application, x0a x0aVar, Bundle bundle) {
        npc npcVar;
        this.e = x0aVar.g();
        this.d = x0aVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            npcVar = npc.H;
            if (npcVar == null) {
                npcVar = new npc(application);
                npc.H = npcVar;
            }
        } else {
            npcVar = new npc(null);
        }
        this.b = npcVar;
    }

    @Override
    public final lpc e(Class cls, g43 g43Var) {
        Constructor a;
        lpc b;
        AutoCloseable autoCloseable;
        Application application;
        Constructor a2;
        g43Var.getClass();
        String str = (String) g43Var.b(lcf.e);
        if (str != null) {
            if (g43Var.b(ypd.a) != null && g43Var.b(ypd.b) != null) {
                Application application2 = (Application) g43Var.b(npc.I);
                boolean isAssignableFrom = vl.class.isAssignableFrom(cls);
                if (isAssignableFrom && application2 != null) {
                    a2 = z0a.a(cls, z0a.a);
                } else {
                    a2 = z0a.a(cls, z0a.b);
                }
                if (a2 == null) {
                    return this.b.e(cls, g43Var);
                }
                if (isAssignableFrom && application2 != null) {
                    return z0a.b(cls, a2, application2, ypd.a(g43Var));
                }
                return z0a.b(cls, a2, ypd.a(g43Var));
            } else if (this.d != null) {
                m76 m76Var = this.d;
                if (m76Var != null) {
                    boolean isAssignableFrom2 = vl.class.isAssignableFrom(cls);
                    if (isAssignableFrom2 && this.a != null) {
                        a = z0a.a(cls, z0a.a);
                    } else {
                        a = z0a.a(cls, z0a.b);
                    }
                    if (a == null) {
                        if (this.a != null) {
                            return this.b.h(cls);
                        }
                        zj5 zj5Var = zj5.F;
                        if (zj5Var == null) {
                            zj5Var = new zj5((byte) 29);
                            zj5.F = zj5Var;
                        }
                        return zj5Var.h(cls);
                    }
                    gp gpVar = this.e;
                    gpVar.getClass();
                    Bundle bundle = this.c;
                    Bundle c = gpVar.c(str);
                    Class[] clsArr = q0a.f;
                    q0a a3 = z6f.a(c, bundle);
                    r0a r0aVar = new r0a(str, a3);
                    r0aVar.a(gpVar, m76Var);
                    l76 l76Var = ((w76) m76Var).b;
                    if (l76Var != l76.b && l76Var.compareTo(l76.d) < 0) {
                        m76Var.a(new ge3(m76Var, gpVar, (byte) 1));
                    } else {
                        gpVar.g();
                    }
                    if (isAssignableFrom2 && (application = this.a) != null) {
                        b = z0a.b(cls, a, application, a3);
                    } else {
                        b = z0a.b(cls, a, a3);
                    }
                    lpc lpcVar = b;
                    lpcVar.getClass();
                    mpc mpcVar = lpcVar.a;
                    if (mpcVar.d) {
                        mpc.a(r0aVar);
                        return lpcVar;
                    }
                    synchronized (mpcVar.a) {
                        autoCloseable = (AutoCloseable) mpcVar.b.put("androidx.lifecycle.savedstate.vm.tag", r0aVar);
                    }
                    mpc.a(autoCloseable);
                    return lpcVar;
                }
                lec.f("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
                return null;
            } else {
                fpb.c("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
                return null;
            }
        }
        fpb.c("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        return null;
    }

    @Override
    public final lpc i(ek2 ek2Var, g43 g43Var) {
        return pvb.a(this, ek2Var, g43Var);
    }
}
