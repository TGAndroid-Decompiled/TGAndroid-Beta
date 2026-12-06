package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
public abstract class ypd {
    public static final ol7 a = new ol7((byte) 25);
    public static final fje b = new Object();
    public static final zj5 c = new zj5((byte) 25);

    public static final q0a a(g43 g43Var) {
        s0a s0aVar;
        Bundle bundle;
        g43Var.getClass();
        x0a x0aVar = (x0a) g43Var.b(a);
        if (x0aVar != null) {
            qpc qpcVar = (qpc) g43Var.b(b);
            if (qpcVar != null) {
                Bundle bundle2 = (Bundle) g43Var.b(c);
                String str = (String) g43Var.b(lcf.e);
                if (str != null) {
                    w0a d = x0aVar.g().d();
                    if (d instanceof s0a) {
                        s0aVar = (s0a) d;
                    } else {
                        s0aVar = null;
                    }
                    if (s0aVar != null) {
                        LinkedHashMap linkedHashMap = c(qpcVar).b;
                        q0a q0aVar = (q0a) linkedHashMap.get(str);
                        if (q0aVar == null) {
                            Class[] clsArr = q0a.f;
                            s0aVar.a();
                            Bundle bundle3 = s0aVar.c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = s0aVar.c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = s0aVar.c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                s0aVar.c = null;
                            }
                            q0a a2 = z6f.a(bundle, bundle2);
                            linkedHashMap.put(str, a2);
                            return a2;
                        }
                        return q0aVar;
                    }
                    fpb.c("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                    return null;
                }
                eg6.i("CreationExtras must have a value by `VIEW_MODEL_KEY`");
                return null;
            }
            eg6.i("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        eg6.i("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        return null;
    }

    public static final void b(x0a x0aVar) {
        l76 l76Var = x0aVar.m().b;
        if (l76Var != l76.b && l76Var != l76.c) {
            eg6.i("Failed requirement.");
        } else if (x0aVar.g().d() == null) {
            s0a s0aVar = new s0a(x0aVar.g(), (qpc) x0aVar);
            x0aVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", s0aVar);
            x0aVar.m().a(new yc9(s0aVar, (byte) 2));
        }
    }

    public static final t0a c(qpc qpcVar) {
        g43 g43Var;
        lcf lcfVar = new lcf((byte) 25);
        ppc f = qpcVar.f();
        if (qpcVar instanceof yi5) {
            g43Var = ((yi5) qpcVar).d();
        } else {
            g43Var = e43.b;
        }
        f.getClass();
        g43Var.getClass();
        return (t0a) new ou9(f, lcfVar, g43Var).t(rf9.a(t0a.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
