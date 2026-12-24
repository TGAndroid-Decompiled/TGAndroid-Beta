package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
public final class zwf extends h7g {
    private static final zwf zzb;
    private int zzd;
    private uyf zze;
    private long zzf;
    private int zzg;
    private p7g zzh;
    private p7g zzi;
    private p7g zzj;
    private p7g zzk;

    static {
        zwf zwfVar = new zwf();
        zzb = zwfVar;
        h7g.e(zwf.class, zwfVar);
    }

    public zwf() {
        d9g d9gVar = d9g.d;
        this.zzh = d9gVar;
        this.zzi = d9gVar;
        this.zzj = d9gVar;
        this.zzk = d9gVar;
    }

    public static xwf l() {
        return (xwf) zzb.j();
    }

    public static void m(zwf zwfVar, uyf uyfVar) {
        zwfVar.zze = uyfVar;
        zwfVar.zzd |= 1;
    }

    public static void n(zwf zwfVar, long j) {
        zwfVar.zzd |= 2;
        zwfVar.zzf = j;
    }

    public static void o(zwf zwfVar, ArrayList arrayList) {
        p7g p7gVar = zwfVar.zzh;
        if (!((x5g) p7gVar).a) {
            p7gVar = h7g.b(p7gVar);
            zwfVar.zzh = p7gVar;
        }
        Charset charset = q7g.a;
        if (p7gVar instanceof ArrayList) {
            ((ArrayList) p7gVar).ensureCapacity(arrayList.size() + p7gVar.size());
        }
        int size = p7gVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = rl4.p(p7gVar.size() - size, "Element at index ", " is null.");
                int size3 = p7gVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        p7gVar.remove(size3);
                    } else {
                        uod.j(p);
                        return;
                    }
                }
            } else {
                p7gVar.add(obj);
            }
        }
    }

    public static void p(zwf zwfVar, ArrayList arrayList) {
        p7g p7gVar = zwfVar.zzi;
        if (!((x5g) p7gVar).a) {
            p7gVar = h7g.b(p7gVar);
            zwfVar.zzi = p7gVar;
        }
        Charset charset = q7g.a;
        if (p7gVar instanceof ArrayList) {
            ((ArrayList) p7gVar).ensureCapacity(arrayList.size() + p7gVar.size());
        }
        int size = p7gVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = rl4.p(p7gVar.size() - size, "Element at index ", " is null.");
                int size3 = p7gVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        p7gVar.remove(size3);
                    } else {
                        uod.j(p);
                        return;
                    }
                }
            } else {
                p7gVar.add(obj);
            }
        }
    }

    public static void q(zwf zwfVar, ArrayList arrayList) {
        p7g p7gVar = zwfVar.zzj;
        if (!((x5g) p7gVar).a) {
            p7gVar = h7g.b(p7gVar);
            zwfVar.zzj = p7gVar;
        }
        Charset charset = q7g.a;
        if (p7gVar instanceof ArrayList) {
            ((ArrayList) p7gVar).ensureCapacity(arrayList.size() + p7gVar.size());
        }
        int size = p7gVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = rl4.p(p7gVar.size() - size, "Element at index ", " is null.");
                int size3 = p7gVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        p7gVar.remove(size3);
                    } else {
                        uod.j(p);
                        return;
                    }
                }
            } else {
                p7gVar.add(obj);
            }
        }
    }

    public static void r(zwf zwfVar, ArrayList arrayList) {
        p7g p7gVar = zwfVar.zzk;
        if (!((x5g) p7gVar).a) {
            p7gVar = h7g.b(p7gVar);
            zwfVar.zzk = p7gVar;
        }
        Charset charset = q7g.a;
        if (p7gVar instanceof ArrayList) {
            ((ArrayList) p7gVar).ensureCapacity(arrayList.size() + p7gVar.size());
        }
        int size = p7gVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = rl4.p(p7gVar.size() - size, "Element at index ", " is null.");
                int size3 = p7gVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        p7gVar.remove(size3);
                    } else {
                        uod.j(p);
                        return;
                    }
                }
            } else {
                p7gVar.add(obj);
            }
        }
    }

    @Override
    public final Object h(int i, h7g h7gVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return null;
                        }
                        return zzb;
                    }
                    return new g7g(zzb);
                }
                return new zwf();
            }
            return new e9g(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", q6g.y, "zzh", vwf.class, "zzi", rwf.class, "zzj", ixf.class, "zzk", dxf.class});
        }
        return (byte) 1;
    }
}
