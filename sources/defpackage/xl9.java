package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
public final class xl9 implements bf6 {
    public final byte a;
    public final Object b;

    public xl9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(ef6 ef6Var, ue6 ue6Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                kaa kaaVar = (kaa) obj;
                if (ue6Var == ue6.ON_CREATE) {
                    ef6Var.m().b(this);
                    Bundle c = kaaVar.g().c("androidx.savedstate.Restarter");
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
                                    Class<? extends U> asSubclass = Class.forName(str2, false, xl9.class.getClassLoader()).asSubclass(iaa.class);
                                    asSubclass.getClass();
                                    try {
                                        Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                        declaredConstructor.setAccessible(true);
                                        try {
                                            Object newInstance = declaredConstructor.newInstance(null);
                                            newInstance.getClass();
                                            iaa iaaVar = (iaa) newInstance;
                                            if (kaaVar instanceof n2d) {
                                                m2d f = ((n2d) kaaVar).f();
                                                pp g = kaaVar.g();
                                                f.getClass();
                                                LinkedHashMap linkedHashMap = f.a;
                                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                                while (it.hasNext()) {
                                                    String str3 = (String) it.next();
                                                    str3.getClass();
                                                    h2d h2dVar = (h2d) linkedHashMap.get(str3);
                                                    h2dVar.getClass();
                                                    eef.a(h2dVar, g, kaaVar.m());
                                                }
                                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                                    g.g();
                                                }
                                            } else {
                                                wzb.b("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                                return;
                                            }
                                        } catch (Exception e) {
                                            nhc.k(y40.i("Failed to instantiate ", str2), e);
                                            return;
                                        }
                                    } catch (NoSuchMethodException e2) {
                                        throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                                    }
                                } catch (ClassNotFoundException e3) {
                                    nhc.k(ny6.m("Class ", str2, " wasn't found"), e3);
                                    return;
                                }
                            }
                            return;
                        }
                        wzb.b("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    return;
                }
                tr7.i("Next event must be ON_CREATE");
                return;
            case 1:
                z25[] z25VarArr = (z25[]) obj;
                if (z25VarArr.length <= 0) {
                    if (z25VarArr.length <= 0) {
                        return;
                    }
                    z25 z25Var = z25VarArr[0];
                    throw null;
                }
                z25 z25Var2 = z25VarArr[0];
                throw null;
            default:
                if (ue6Var == ue6.ON_CREATE) {
                    ef6Var.m().b(this);
                    ((faa) obj).a();
                    return;
                }
                throw new IllegalStateException(("Next event must be ON_CREATE, it was " + ue6Var).toString());
        }
    }
}
