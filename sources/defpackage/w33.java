package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
public final class w33 implements us4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public w33(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final Object invoke() {
        Object obj;
        String[] names;
        String str;
        byte b = this.a;
        icc iccVar = icc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((ws4) obj3).invoke(((hb9) obj2).a);
                return iccVar;
            case 1:
                ((ws4) obj3).invoke(((hb9) obj2).a);
                return iccVar;
            default:
                hba hbaVar = (hba) obj3;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                nid.a((my5) obj2, hbaVar);
                int f = hbaVar.f();
                for (int i = 0; i < f; i++) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : hbaVar.h(i)) {
                        if (obj4 instanceof vy5) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.size() == 1) {
                        obj = arrayList.get(0);
                    } else {
                        obj = null;
                    }
                    vy5 vy5Var = (vy5) obj;
                    if (vy5Var != null && (names = vy5Var.names()) != null) {
                        for (String str2 : names) {
                            if (pt5.a(hbaVar.e(), jba.c)) {
                                str = "enum value";
                            } else {
                                str = "property";
                            }
                            if (!linkedHashMap.containsKey(str2)) {
                                linkedHashMap.put(str2, Integer.valueOf(i));
                            } else {
                                throw new IllegalArgumentException("The suggested name '" + str2 + "' for " + str + ' ' + hbaVar.g(i) + " is already one of the names for " + str + ' ' + hbaVar.g(((Number) um6.a(linkedHashMap, str2)).intValue()) + " in " + hbaVar);
                            }
                        }
                        continue;
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return d44.a;
                }
                return linkedHashMap;
        }
    }
}
