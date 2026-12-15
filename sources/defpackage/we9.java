package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
public final class we9 implements s96 {
    public final byte a;
    public final Object b;

    public we9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(v96 v96Var, l96 l96Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                p2a p2aVar = (p2a) obj;
                if (l96Var == l96.ON_CREATE) {
                    v96Var.m().b(this);
                    Bundle c = p2aVar.g().c("androidx.savedstate.Restarter");
                    if (c != null) {
                        ArrayList<String> stringArrayList = c.getStringArrayList("classes_to_restore");
                        if (stringArrayList != null) {
                            int size = stringArrayList.size();
                            int i = 0;
                            while (i < size) {
                                String str = stringArrayList.get(i);
                                i++;
                                String str2 = str;
                                try {
                                    Class<? extends U> asSubclass = Class.forName(str2, false, we9.class.getClassLoader()).asSubclass(n2a.class);
                                    asSubclass.getClass();
                                    try {
                                        Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                        declaredConstructor.setAccessible(true);
                                        try {
                                            Object newInstance = declaredConstructor.newInstance(null);
                                            newInstance.getClass();
                                            n2a n2aVar = (n2a) newInstance;
                                            if (p2aVar instanceof trc) {
                                                src f = ((trc) p2aVar).f();
                                                op g = p2aVar.g();
                                                f.getClass();
                                                LinkedHashMap linkedHashMap = f.a;
                                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                                while (it.hasNext()) {
                                                    String str3 = (String) it.next();
                                                    str3.getClass();
                                                    orc orcVar = (orc) linkedHashMap.get(str3);
                                                    orcVar.getClass();
                                                    d3f.a(orcVar, g, p2aVar.m());
                                                }
                                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                                    g.g();
                                                }
                                            } else {
                                                irb.b("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                                return;
                                            }
                                        } catch (Exception e) {
                                            gfc.h(o40.j("Failed to instantiate ", str2), e);
                                            return;
                                        }
                                    } catch (NoSuchMethodException e2) {
                                        throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                                    }
                                } catch (ClassNotFoundException e3) {
                                    gfc.h(go4.x("Class ", str2, " wasn't found"), e3);
                                    return;
                                }
                            }
                            return;
                        }
                        irb.b("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    return;
                }
                f57.a("Next event must be ON_CREATE");
                return;
            case 1:
                ty4[] ty4VarArr = (ty4[]) obj;
                if (ty4VarArr.length <= 0) {
                    if (ty4VarArr.length <= 0) {
                        return;
                    }
                    ty4 ty4Var = ty4VarArr[0];
                    throw null;
                }
                ty4 ty4Var2 = ty4VarArr[0];
                throw null;
            default:
                if (l96Var == l96.ON_CREATE) {
                    v96Var.m().b(this);
                    ((k2a) obj).a();
                    return;
                }
                throw new IllegalStateException(("Next event must be ON_CREATE, it was " + l96Var).toString());
        }
    }
}
