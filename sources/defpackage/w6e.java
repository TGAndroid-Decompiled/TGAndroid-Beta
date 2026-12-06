package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class w6e {
    public static final w6e c = new w6e();
    public final m1e a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public w6e() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        m1e m1eVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                m1eVar = (m1e) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                m1eVar = null;
            }
            if (m1eVar != null) {
                break;
            }
        }
        this.a = m1eVar == null ? new m1e() : m1eVar;
    }

    public final y7e a(Class cls) {
        boolean z;
        r5e r5eVar;
        wzd wzdVar;
        mbe mbeVar;
        osd osdVar;
        b3e b3eVar;
        y7e n;
        Class cls2;
        Charset charset = iwd.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            y7e y7eVar = (y7e) concurrentHashMap.get(cls);
            if (y7eVar == null) {
                m1e m1eVar = this.a;
                m1eVar.getClass();
                Class cls3 = j8e.a;
                if (!zvd.class.isAssignableFrom(cls) && (cls2 = j8e.a) != null && !cls2.isAssignableFrom(cls)) {
                    eg6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                i7e zzb = m1eVar.a.zzb(cls);
                if ((zzb.b.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (zvd.class.isAssignableFrom(cls)) {
                        n = new b5e(j8e.d, xsd.a, zzb.a);
                    } else {
                        mbe mbeVar2 = j8e.b;
                        osd osdVar2 = xsd.b;
                        if (osdVar2 != null) {
                            n = new b5e(mbeVar2, osdVar2, zzb.a);
                        } else {
                            fpb.c("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else {
                    if (zvd.class.isAssignableFrom(cls)) {
                        int i = zzb.b.d & 1;
                        r5eVar = y5e.b;
                        if (i == 1) {
                            wzdVar = wzd.b;
                            mbeVar = j8e.d;
                            osdVar = xsd.a;
                        } else {
                            wzdVar = wzd.b;
                            mbeVar = j8e.d;
                            osdVar = null;
                        }
                        b3eVar = h3e.b;
                    } else {
                        if ((zzb.b.d & 1) == 1) {
                            r5eVar = y5e.a;
                            wzdVar = wzd.a;
                            mbeVar = j8e.b;
                            osdVar = xsd.b;
                            if (osdVar == null) {
                                fpb.c("Protobuf runtime is not correctly loaded.");
                                return null;
                            }
                        } else {
                            r5eVar = y5e.a;
                            wzdVar = wzd.a;
                            mbeVar = j8e.c;
                            osdVar = null;
                        }
                        b3eVar = h3e.a;
                    }
                    n = p4e.n(zzb, r5eVar, wzdVar, mbeVar, osdVar, b3eVar);
                }
                y7e y7eVar2 = (y7e) concurrentHashMap.putIfAbsent(cls, n);
                if (y7eVar2 != null) {
                    return y7eVar2;
                }
                return n;
            }
            return y7eVar;
        }
        i8d.i("messageType");
        return null;
    }
}
