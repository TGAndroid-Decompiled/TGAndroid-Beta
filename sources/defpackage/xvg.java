package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class xvg {
    public static final xvg c = new xvg();
    public final mqg a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public xvg() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        mqg mqgVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                mqgVar = (mqg) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                mqgVar = null;
            }
            if (mqgVar != null) {
                break;
            }
        }
        this.a = mqgVar == null ? new mqg() : mqgVar;
    }

    public final zwg a(Class cls) {
        boolean z;
        sug sugVar;
        yog yogVar;
        n0h n0hVar;
        phg phgVar;
        bsg bsgVar;
        zwg n;
        Class cls2;
        Charset charset = klg.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            zwg zwgVar = (zwg) concurrentHashMap.get(cls);
            if (zwgVar == null) {
                mqg mqgVar = this.a;
                mqgVar.getClass();
                Class cls3 = kxg.a;
                if (!blg.class.isAssignableFrom(cls) && (cls2 = kxg.a) != null && !cls2.isAssignableFrom(cls)) {
                    ji6.l("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                jwg zzb = mqgVar.a.zzb(cls);
                if ((zzb.b.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (blg.class.isAssignableFrom(cls)) {
                        n = new bug(kxg.d, zhg.a, zzb.a);
                    } else {
                        n0h n0hVar2 = kxg.b;
                        phg phgVar2 = zhg.b;
                        if (phgVar2 != null) {
                            n = new bug(n0hVar2, phgVar2, zzb.a);
                        } else {
                            vce.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else {
                    if (blg.class.isAssignableFrom(cls)) {
                        int i = zzb.b.d & 1;
                        sugVar = zug.b;
                        if (i == 1) {
                            yogVar = yog.b;
                            n0hVar = kxg.d;
                            phgVar = zhg.a;
                        } else {
                            yogVar = yog.b;
                            n0hVar = kxg.d;
                            phgVar = null;
                        }
                        bsgVar = hsg.b;
                    } else {
                        if ((zzb.b.d & 1) == 1) {
                            sugVar = zug.a;
                            yogVar = yog.a;
                            n0hVar = kxg.b;
                            phgVar = zhg.b;
                            if (phgVar == null) {
                                vce.b("Protobuf runtime is not correctly loaded.");
                                return null;
                            }
                        } else {
                            sugVar = zug.a;
                            yogVar = yog.a;
                            n0hVar = kxg.c;
                            phgVar = null;
                        }
                        bsgVar = hsg.a;
                    }
                    n = ptg.n(zzb, sugVar, yogVar, n0hVar, phgVar, bsgVar);
                }
                zwg zwgVar2 = (zwg) concurrentHashMap.putIfAbsent(cls, n);
                if (zwgVar2 != null) {
                    return zwgVar2;
                }
                return n;
            }
            return zwgVar;
        }
        i1g.h("messageType");
        return null;
    }
}
