package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
public final class zf9 implements ea6 {
    public final byte a;
    public final Object b;

    public zf9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(ha6 ha6Var, x96 x96Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v3a v3aVar = (v3a) obj;
                if (x96Var == x96.ON_CREATE) {
                    ha6Var.m().b(this);
                    Bundle c = v3aVar.g().c("androidx.savedstate.Restarter");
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
                                    Class<? extends U> asSubclass = Class.forName(str2, false, zf9.class.getClassLoader()).asSubclass(t3a.class);
                                    asSubclass.getClass();
                                    try {
                                        Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                        declaredConstructor.setAccessible(true);
                                        try {
                                            Object newInstance = declaredConstructor.newInstance(null);
                                            newInstance.getClass();
                                            t3a t3aVar = (t3a) newInstance;
                                            if (v3aVar instanceof oif) {
                                                nif f = ((oif) v3aVar).f();
                                                aq g = v3aVar.g();
                                                f.getClass();
                                                LinkedHashMap linkedHashMap = f.a;
                                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                                while (it.hasNext()) {
                                                    String str3 = (String) it.next();
                                                    str3.getClass();
                                                    hif hifVar = (hif) linkedHashMap.get(str3);
                                                    hifVar.getClass();
                                                    juh.a(hifVar, g, v3aVar.m());
                                                }
                                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                                    g.g();
                                                }
                                            } else {
                                                rfe.b("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                                return;
                                            }
                                        } catch (Exception e) {
                                            cze.g(h50.i("Failed to instantiate ", str2), e);
                                            return;
                                        }
                                    } catch (NoSuchMethodException e2) {
                                        throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                                    }
                                } catch (ClassNotFoundException e3) {
                                    cze.g(zt6.o("Class ", str2, " wasn't found"), e3);
                                    return;
                                }
                            }
                            return;
                        }
                        rfe.b("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    return;
                }
                dn7.j("Next event must be ON_CREATE");
                return;
            case 1:
                yz4[] yz4VarArr = (yz4[]) obj;
                if (yz4VarArr.length <= 0) {
                    if (yz4VarArr.length <= 0) {
                        return;
                    }
                    yz4 yz4Var = yz4VarArr[0];
                    throw null;
                }
                yz4 yz4Var2 = yz4VarArr[0];
                throw null;
            default:
                if (x96Var == x96.ON_CREATE) {
                    ha6Var.m().b(this);
                    ((q3a) obj).a();
                    return;
                }
                throw new IllegalStateException(("Next event must be ON_CREATE, it was " + x96Var).toString());
        }
    }
}
