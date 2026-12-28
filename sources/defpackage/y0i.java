package defpackage;

import java.util.Map;
public abstract class y0i {
    public static u1f a(u1f u1fVar, String[] strArr, Map map) {
        int i = 0;
        if (u1fVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (u1f) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                u1f u1fVar2 = new u1f();
                int length = strArr.length;
                while (i < length) {
                    u1fVar2.a((u1f) map.get(strArr[i]));
                    i++;
                }
                return u1fVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                u1fVar.a((u1f) map.get(strArr[0]));
                return u1fVar;
            } else if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    u1fVar.a((u1f) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return u1fVar;
    }
}
