package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
public final class x43 implements dv4 {
    public final byte a;
    public final Object b;
    public final Object c;

    public x43(Object obj, Object obj2, byte b) {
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
        whc whcVar = whc.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((fv4) obj3).invoke(((sg9) obj2).a);
                return whcVar;
            case 1:
                ((fv4) obj3).invoke(((sg9) obj2).a);
                return whcVar;
            default:
                oga ogaVar = (oga) obj3;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                kod.a((g26) obj2, ogaVar);
                int f = ogaVar.f();
                for (int i = 0; i < f; i++) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : ogaVar.h(i)) {
                        if (obj4 instanceof p26) {
                            arrayList.add(obj4);
                        }
                    }
                    if (arrayList.size() == 1) {
                        obj = arrayList.get(0);
                    } else {
                        obj = null;
                    }
                    p26 p26Var = (p26) obj;
                    if (p26Var != null && (names = p26Var.names()) != null) {
                        for (String str2 : names) {
                            if (hx5.a(ogaVar.e(), qga.c)) {
                                str = "enum value";
                            } else {
                                str = "property";
                            }
                            if (!linkedHashMap.containsKey(str2)) {
                                linkedHashMap.put(str2, Integer.valueOf(i));
                            } else {
                                throw new IllegalArgumentException("The suggested name '" + str2 + "' for " + str + ' ' + ogaVar.g(i) + " is already one of the names for " + str + ' ' + ogaVar.g(((Number) sq6.a(linkedHashMap, str2)).intValue()) + " in " + ogaVar);
                            }
                        }
                        continue;
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    return k54.a;
                }
                return linkedHashMap;
        }
    }
}
