package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class wce {
    public static final wce c = new wce();
    public final m7e a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public wce() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        m7e m7eVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                m7eVar = (m7e) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                m7eVar = null;
            }
            if (m7eVar != null) {
                break;
            }
        }
        this.a = m7eVar == null ? new m7e() : m7eVar;
    }

    public final yde a(Class cls) {
        boolean z;
        rbe rbeVar;
        y5e y5eVar;
        nhe nheVar;
        oyd oydVar;
        b9e b9eVar;
        yde n;
        Class cls2;
        Charset charset = k2e.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            yde ydeVar = (yde) concurrentHashMap.get(cls);
            if (ydeVar == null) {
                m7e m7eVar = this.a;
                m7eVar.getClass();
                Class cls3 = jee.a;
                if (!b2e.class.isAssignableFrom(cls) && (cls2 = jee.a) != null && !cls2.isAssignableFrom(cls)) {
                    vi6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                ide zzb = m7eVar.a.zzb(cls);
                if ((zzb.b.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (b2e.class.isAssignableFrom(cls)) {
                        n = new bbe(jee.d, yyd.a, zzb.a);
                    } else {
                        nhe nheVar2 = jee.b;
                        oyd oydVar2 = yyd.b;
                        if (oydVar2 != null) {
                            n = new bbe(nheVar2, oydVar2, zzb.a);
                        } else {
                            cub.b("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else {
                    if (b2e.class.isAssignableFrom(cls)) {
                        int i = zzb.b.d & 1;
                        rbeVar = ybe.b;
                        if (i == 1) {
                            y5eVar = y5e.b;
                            nheVar = jee.d;
                            oydVar = yyd.a;
                        } else {
                            y5eVar = y5e.b;
                            nheVar = jee.d;
                            oydVar = null;
                        }
                        b9eVar = h9e.b;
                    } else {
                        if ((zzb.b.d & 1) == 1) {
                            rbeVar = ybe.a;
                            y5eVar = y5e.a;
                            nheVar = jee.b;
                            oydVar = yyd.b;
                            if (oydVar == null) {
                                cub.b("Protobuf runtime is not correctly loaded.");
                                return null;
                            }
                        } else {
                            rbeVar = ybe.a;
                            y5eVar = y5e.a;
                            nheVar = jee.c;
                            oydVar = null;
                        }
                        b9eVar = h9e.a;
                    }
                    n = pae.n(zzb, rbeVar, y5eVar, nheVar, oydVar, b9eVar);
                }
                yde ydeVar2 = (yde) concurrentHashMap.putIfAbsent(cls, n);
                if (ydeVar2 != null) {
                    return ydeVar2;
                }
                return n;
            }
            return ydeVar;
        }
        hed.f("messageType");
        return null;
    }
}
