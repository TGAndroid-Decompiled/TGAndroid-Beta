package defpackage;

import j$.util.DesugarCollections;
import java.util.LinkedHashMap;
import java.util.Map;
public final class wm4 {
    public static final wm4 a = new Object();
    public static final Map b = DesugarCollections.synchronizedMap(new LinkedHashMap());

    public static um4 a(iia iiaVar) {
        Map map = b;
        map.getClass();
        Object obj = map.get(iiaVar);
        if (obj != null) {
            return (um4) obj;
        }
        ul4.g(iiaVar, ". Dependencies should be added at class load time.", "Cannot get dependency ");
        return null;
    }

    public final java.lang.Object b(defpackage.gz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wm4.b(gz2):java.lang.Object");
    }
}
