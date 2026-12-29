package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;
public abstract class xig {
    public static final d5i a = new d5i((byte) 26);
    public static final d8i b = new d8i((byte) 26);
    public static final ach c = new Object();

    public static final o3a a(a43 a43Var) {
        q3a q3aVar;
        Bundle bundle;
        a43Var.getClass();
        v3a v3aVar = (v3a) a43Var.b(a);
        if (v3aVar != null) {
            oif oifVar = (oif) a43Var.b(b);
            if (oifVar != null) {
                Bundle bundle2 = (Bundle) a43Var.b(c);
                String str = (String) a43Var.b(jbi.e);
                if (str != null) {
                    u3a d = v3aVar.g().d();
                    if (d instanceof q3a) {
                        q3aVar = (q3a) d;
                    } else {
                        q3aVar = null;
                    }
                    if (q3aVar != null) {
                        LinkedHashMap linkedHashMap = c(oifVar).b;
                        o3a o3aVar = (o3a) linkedHashMap.get(str);
                        if (o3aVar == null) {
                            Class[] clsArr = o3a.f;
                            q3aVar.a();
                            Bundle bundle3 = q3aVar.c;
                            if (bundle3 != null) {
                                bundle = bundle3.getBundle(str);
                            } else {
                                bundle = null;
                            }
                            Bundle bundle4 = q3aVar.c;
                            if (bundle4 != null) {
                                bundle4.remove(str);
                            }
                            Bundle bundle5 = q3aVar.c;
                            if (bundle5 != null && bundle5.isEmpty()) {
                                q3aVar.c = null;
                            }
                            o3a a2 = r0i.a(bundle, bundle2);
                            linkedHashMap.put(str, a2);
                            return a2;
                        }
                        return o3aVar;
                    }
                    rfe.b("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
                    return null;
                }
                ej6.j("CreationExtras must have a value by `VIEW_MODEL_KEY`");
                return null;
            }
            ej6.j("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        ej6.j("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        return null;
    }

    public static final void b(v3a v3aVar) {
        y96 y96Var = v3aVar.m().b;
        if (y96Var != y96.b && y96Var != y96.c) {
            ej6.j("Failed requirement.");
        } else if (v3aVar.g().d() == null) {
            q3a q3aVar = new q3a(v3aVar.g(), (oif) v3aVar);
            v3aVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", q3aVar);
            v3aVar.m().a(new zf9(q3aVar, (byte) 2));
        }
    }

    public static final r3a c(oif oifVar) {
        a43 a43Var;
        jbi jbiVar = new jbi((byte) 26);
        nif f = oifVar.f();
        if (oifVar instanceof fl5) {
            a43Var = ((fl5) oifVar).d();
        } else {
            a43Var = y33.b;
        }
        f.getClass();
        a43Var.getClass();
        return (r3a) new cc7(f, jbiVar, a43Var).D(pi9.a(r3a.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
