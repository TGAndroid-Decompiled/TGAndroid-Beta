package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
public abstract class xof {
    public static final sr5 a = new Object();
    public static final ju7 b = new Object();
    public static final zn2 c = new zn2((byte) 26);

    public static final jba a(x63 x63Var) {
        lba lbaVar;
        Bundle bundle;
        x63Var.getClass();
        qba qbaVar = (qba) x63Var.b(a);
        if (qbaVar != null) {
            doe doeVar = (doe) x63Var.b(b);
            if (doeVar != null) {
                Bundle bundle2 = (Bundle) x63Var.b(c);
                String str = (String) x63Var.b(ihh.e);
                if (str != null) {
                    pba d = qbaVar.g().d();
                    if (d instanceof lba) {
                        lbaVar = (lba) d;
                    } else {
                        lbaVar = null;
                    }
                    if (lbaVar != null) {
                        LinkedHashMap linkedHashMap = c(doeVar).b;
                        jba jbaVar = (jba) linkedHashMap.get(str);
                        if (jbaVar == null) {
                            Class[] clsArr = jba.f;
                            lbaVar.a();
                            Bundle bundle3 = lbaVar.c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = lbaVar.c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = lbaVar.c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                lbaVar.c = null;
                            }
                            jba a2 = j6h.a(bundle, bundle2);
                            linkedHashMap.put(str, a2);
                            return a2;
                        }
                        return jbaVar;
                    }
                    dld.b("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                    return null;
                }
                po6.j("CreationExtras must have a value by `VIEW_MODEL_KEY`");
                return null;
            }
            po6.j("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        po6.j("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        return null;
    }

    public static final void b(qba qbaVar) {
        wf6 wf6Var = qbaVar.m().b;
        if (wf6Var != wf6.b && wf6Var != wf6.c) {
            po6.j("Failed requirement.");
        } else if (qbaVar.g().d() == null) {
            lba lbaVar = new lba(qbaVar.g(), (doe) qbaVar);
            qbaVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", lbaVar);
            qbaVar.m().a(new ln9(lbaVar, (byte) 2));
        }
    }

    public static final mba c(doe doeVar) {
        x63 x63Var;
        ?? obj = new Object();
        coe f = doeVar.f();
        if (doeVar instanceof rq5) {
            x63Var = ((rq5) doeVar).d();
        } else {
            x63Var = v63.b;
        }
        f.getClass();
        x63Var.getClass();
        return (mba) new sh8(f, (aoe) obj, x63Var).P(cq9.a(mba.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
