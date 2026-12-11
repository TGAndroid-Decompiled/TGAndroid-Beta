package defpackage;

import java.util.Map;
public abstract class xaf {
    public static zec a(zec zecVar, String[] strArr, Map map) {
        int i = 0;
        if (zecVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (zec) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                zec zecVar2 = new zec();
                int length = strArr.length;
                while (i < length) {
                    zecVar2.a((zec) map.get(strArr[i]));
                    i++;
                }
                return zecVar2;
            }
        } else if (strArr != null) {
            if (strArr.length == 1) {
                zecVar.a((zec) map.get(strArr[0]));
                return zecVar;
            } else if (strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    zecVar.a((zec) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return zecVar;
    }
}
