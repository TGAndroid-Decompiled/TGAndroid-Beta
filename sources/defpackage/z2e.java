package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.nio.charset.Charset;
public final class z2e {
    public static final z2e c = new z2e();
    public final pxd a;
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public z2e() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        pxd pxdVar = null;
        for (int i = 0; i <= 0; i++) {
            try {
                pxdVar = (pxd) Class.forName(strArr[0]).getConstructor(null).newInstance(null);
            } catch (Throwable unused) {
                pxdVar = null;
            }
            if (pxdVar != null) {
                break;
            }
        }
        this.a = pxdVar == null ? new pxd() : pxdVar;
    }

    public final b4e a(Class cls) {
        boolean z;
        u1e u1eVar;
        zvd zvdVar;
        p7e p7eVar;
        pod podVar;
        ezd ezdVar;
        b4e n;
        Class cls2;
        Charset charset = ksd.a;
        if (cls != null) {
            ConcurrentHashMap concurrentHashMap = this.b;
            b4e b4eVar = (b4e) concurrentHashMap.get(cls);
            if (b4eVar == null) {
                pxd pxdVar = this.a;
                pxdVar.getClass();
                Class cls3 = m4e.a;
                if (!bsd.class.isAssignableFrom(cls) && (cls2 = m4e.a) != null && !cls2.isAssignableFrom(cls)) {
                    wd6.i("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                    return null;
                }
                l3e zzb = pxdVar.a.zzb(cls);
                if ((zzb.b.d & 2) == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (bsd.class.isAssignableFrom(cls)) {
                        n = new e1e(m4e.d, zod.a, zzb.a);
                    } else {
                        p7e p7eVar2 = m4e.b;
                        pod podVar2 = zod.b;
                        if (podVar2 != null) {
                            n = new e1e(p7eVar2, podVar2, zzb.a);
                        } else {
                            llb.g("Protobuf runtime is not correctly loaded.");
                            return null;
                        }
                    }
                } else {
                    if (bsd.class.isAssignableFrom(cls)) {
                        int i = zzb.b.d & 1;
                        u1eVar = b2e.b;
                        if (i == 1) {
                            zvdVar = zvd.b;
                            p7eVar = m4e.d;
                            podVar = zod.a;
                        } else {
                            zvdVar = zvd.b;
                            p7eVar = m4e.d;
                            podVar = null;
                        }
                        ezdVar = kzd.b;
                    } else {
                        if ((zzb.b.d & 1) == 1) {
                            u1eVar = b2e.a;
                            zvdVar = zvd.a;
                            p7eVar = m4e.b;
                            podVar = zod.b;
                            if (podVar == null) {
                                llb.g("Protobuf runtime is not correctly loaded.");
                                return null;
                            }
                        } else {
                            u1eVar = b2e.a;
                            zvdVar = zvd.a;
                            p7eVar = m4e.c;
                            podVar = null;
                        }
                        ezdVar = kzd.a;
                    }
                    n = s0e.n(zzb, u1eVar, zvdVar, p7eVar, podVar, ezdVar);
                }
                b4e b4eVar2 = (b4e) concurrentHashMap.putIfAbsent(cls, n);
                if (b4eVar2 != null) {
                    return b4eVar2;
                }
                return n;
            }
            return b4eVar;
        }
        p4d.j("messageType");
        return null;
    }
}
