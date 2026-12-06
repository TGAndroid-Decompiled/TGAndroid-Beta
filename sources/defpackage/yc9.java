package defpackage;

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
public final class yc9 implements r76 {
    public final byte a;
    public final Object b;

    public yc9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void b(u76 u76Var, k76 k76Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                x0a x0aVar = (x0a) obj;
                if (k76Var == k76.ON_CREATE) {
                    u76Var.m().b(this);
                    Bundle c = x0aVar.g().c("androidx.savedstate.Restarter");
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
                                    Class<? extends U> asSubclass = Class.forName(str2, false, yc9.class.getClassLoader()).asSubclass(v0a.class);
                                    asSubclass.getClass();
                                    try {
                                        Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                        declaredConstructor.setAccessible(true);
                                        try {
                                            Object newInstance = declaredConstructor.newInstance(null);
                                            newInstance.getClass();
                                            v0a v0aVar = (v0a) newInstance;
                                            if (x0aVar instanceof qpc) {
                                                ppc f = ((qpc) x0aVar).f();
                                                gp g = x0aVar.g();
                                                f.getClass();
                                                LinkedHashMap linkedHashMap = f.a;
                                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                                while (it.hasNext()) {
                                                    String str3 = (String) it.next();
                                                    str3.getClass();
                                                    lpc lpcVar = (lpc) linkedHashMap.get(str3);
                                                    lpcVar.getClass();
                                                    u0f.a(lpcVar, g, x0aVar.m());
                                                }
                                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                                    g.g();
                                                }
                                            } else {
                                                fpb.c("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                                return;
                                            }
                                        } catch (Exception e) {
                                            lec.g(f10.i("Failed to instantiate ", str2), e);
                                            return;
                                        }
                                    } catch (NoSuchMethodException e2) {
                                        throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                                    }
                                } catch (ClassNotFoundException e3) {
                                    lec.g(xg4.y("Class ", str2, " wasn't found"), e3);
                                    return;
                                }
                            }
                            return;
                        }
                        fpb.c("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    return;
                }
                s37.b("Next event must be ON_CREATE");
                return;
            case 1:
                dy4[] dy4VarArr = (dy4[]) obj;
                if (dy4VarArr.length <= 0) {
                    if (dy4VarArr.length <= 0) {
                        return;
                    }
                    dy4 dy4Var = dy4VarArr[0];
                    throw null;
                }
                dy4 dy4Var2 = dy4VarArr[0];
                throw null;
            default:
                if (k76Var == k76.ON_CREATE) {
                    u76Var.m().b(this);
                    ((s0a) obj).a();
                    return;
                }
                throw new IllegalStateException(("Next event must be ON_CREATE, it was " + k76Var).toString());
        }
    }
}
