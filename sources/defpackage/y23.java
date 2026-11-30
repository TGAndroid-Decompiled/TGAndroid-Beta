package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
public final class y23 implements ps4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public y23(Object obj, Object obj2, byte b) {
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
        xbc xbcVar = xbc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((rs4) obj3).invoke(((xa9) obj2).a);
                return xbcVar;
            case 1:
                ((rs4) obj3).invoke(((xa9) obj2).a);
                return xbcVar;
            default:
                bba bbaVar = (bba) obj3;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                aid.a((rx5) obj2, bbaVar);
                int f = bbaVar.f();
                for (int i = 0; i < f; i++) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : bbaVar.h(i)) {
                        if (obj4 instanceof ay5) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.size() == 1) {
                        obj = arrayList.get(0);
                    } else {
                        obj = null;
                    }
                    ay5 ay5Var = (ay5) obj;
                    if (ay5Var != null && (names = ay5Var.names()) != null) {
                        for (String str2 : names) {
                            if (us5.a(bbaVar.e(), dba.c)) {
                                str = "enum value";
                            } else {
                                str = "property";
                            }
                            if (!linkedHashMap.containsKey(str2)) {
                                linkedHashMap.put(str2, Integer.valueOf(i));
                            } else {
                                throw new IllegalArgumentException("The suggested name '" + str2 + "' for " + str + ' ' + bbaVar.g(i) + " is already one of the names for " + str + ' ' + bbaVar.g(((Number) zl6.a(linkedHashMap, str2)).intValue()) + " in " + bbaVar);
                            }
                        }
                        continue;
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return h34.a;
                }
                return linkedHashMap;
        }
    }
}
