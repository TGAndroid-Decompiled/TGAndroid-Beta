package defpackage;

import java.util.LinkedHashMap;
public final class wvg {
    public static jvg a(Object obj, Object obj2) {
        jvg jvgVar = (jvg) obj;
        jvg jvgVar2 = (jvg) obj2;
        if (!jvgVar2.isEmpty()) {
            if (!jvgVar.a) {
                if (jvgVar.isEmpty()) {
                    jvgVar = new jvg();
                } else {
                    ?? linkedHashMap = new LinkedHashMap(jvgVar);
                    linkedHashMap.a = true;
                    jvgVar = linkedHashMap;
                }
            }
            jvgVar.b();
            if (!jvgVar2.isEmpty()) {
                jvgVar.putAll(jvgVar2);
            }
        }
        return jvgVar;
    }
}
