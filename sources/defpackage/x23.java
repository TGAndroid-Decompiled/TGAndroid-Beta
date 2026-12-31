package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
public final class x23 implements fu4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public x23(Object obj, Object obj2, byte b) {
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
        fgf fgfVar = fgf.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((hu4) obj3).invoke(((cd9) obj2).a);
                return fgfVar;
            case 1:
                ((hu4) obj3).invoke(((cd9) obj2).a);
                return fgfVar;
            default:
                hca hcaVar = (hca) obj3;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                iog.a((c06) obj2, hcaVar);
                int f = hcaVar.f();
                for (int i = 0; i < f; i++) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : hcaVar.h(i)) {
                        if (obj4 instanceof l06) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.size() == 1) {
                        obj = arrayList.get(0);
                    } else {
                        obj = null;
                    }
                    l06 l06Var = (l06) obj;
                    if (l06Var != null && (names = l06Var.names()) != null) {
                        for (String str2 : names) {
                            if (lv5.a(hcaVar.e(), jca.c)) {
                                str = "enum value";
                            } else {
                                str = "property";
                            }
                            if (!linkedHashMap.containsKey(str2)) {
                                linkedHashMap.put(str2, Integer.valueOf(i));
                            } else {
                                throw new IllegalArgumentException("The suggested name '" + str2 + "' for " + str + ' ' + hcaVar.g(i) + " is already one of the names for " + str + ' ' + hcaVar.g(((Number) bp6.a(linkedHashMap, str2)).intValue()) + " in " + hcaVar);
                            }
                        }
                        continue;
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return g44.a;
                }
                return linkedHashMap;
        }
    }
}
