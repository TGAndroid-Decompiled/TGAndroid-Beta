package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
public final class zbf extends imf {
    private static final zbf zzb;
    private int zzd;
    private vdf zze;
    private long zzf;
    private int zzg;
    private qmf zzh;
    private qmf zzi;
    private qmf zzj;
    private qmf zzk;

    static {
        zbf zbfVar = new zbf();
        zzb = zbfVar;
        imf.e(zbf.class, zbfVar);
    }

    public zbf() {
        eof eofVar = eof.d;
        this.zzh = eofVar;
        this.zzi = eofVar;
        this.zzj = eofVar;
        this.zzk = eofVar;
    }

    public static xbf l() {
        return (xbf) zzb.j();
    }

    public static void m(zbf zbfVar, vdf vdfVar) {
        zbfVar.zze = vdfVar;
        zbfVar.zzd |= 1;
    }

    public static void n(zbf zbfVar, long j) {
        zbfVar.zzd |= 2;
        zbfVar.zzf = j;
    }

    public static void o(zbf zbfVar, ArrayList arrayList) {
        qmf qmfVar = zbfVar.zzh;
        if (!((ykf) qmfVar).a) {
            qmfVar = imf.b(qmfVar);
            zbfVar.zzh = qmfVar;
        }
        Charset charset = rmf.a;
        if (qmfVar instanceof ArrayList) {
            ((ArrayList) qmfVar).ensureCapacity(arrayList.size() + qmfVar.size());
        }
        int size = qmfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = me4.n(qmfVar.size() - size, "Element at index ", " is null.");
                int size3 = qmfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        qmfVar.remove(size3);
                    } else {
                        m6d.h(n);
                        return;
                    }
                }
            } else {
                qmfVar.add(obj);
            }
        }
    }

    public static void p(zbf zbfVar, ArrayList arrayList) {
        qmf qmfVar = zbfVar.zzi;
        if (!((ykf) qmfVar).a) {
            qmfVar = imf.b(qmfVar);
            zbfVar.zzi = qmfVar;
        }
        Charset charset = rmf.a;
        if (qmfVar instanceof ArrayList) {
            ((ArrayList) qmfVar).ensureCapacity(arrayList.size() + qmfVar.size());
        }
        int size = qmfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = me4.n(qmfVar.size() - size, "Element at index ", " is null.");
                int size3 = qmfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        qmfVar.remove(size3);
                    } else {
                        m6d.h(n);
                        return;
                    }
                }
            } else {
                qmfVar.add(obj);
            }
        }
    }

    public static void q(zbf zbfVar, ArrayList arrayList) {
        qmf qmfVar = zbfVar.zzj;
        if (!((ykf) qmfVar).a) {
            qmfVar = imf.b(qmfVar);
            zbfVar.zzj = qmfVar;
        }
        Charset charset = rmf.a;
        if (qmfVar instanceof ArrayList) {
            ((ArrayList) qmfVar).ensureCapacity(arrayList.size() + qmfVar.size());
        }
        int size = qmfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = me4.n(qmfVar.size() - size, "Element at index ", " is null.");
                int size3 = qmfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        qmfVar.remove(size3);
                    } else {
                        m6d.h(n);
                        return;
                    }
                }
            } else {
                qmfVar.add(obj);
            }
        }
    }

    public static void r(zbf zbfVar, ArrayList arrayList) {
        qmf qmfVar = zbfVar.zzk;
        if (!((ykf) qmfVar).a) {
            qmfVar = imf.b(qmfVar);
            zbfVar.zzk = qmfVar;
        }
        Charset charset = rmf.a;
        if (qmfVar instanceof ArrayList) {
            ((ArrayList) qmfVar).ensureCapacity(arrayList.size() + qmfVar.size());
        }
        int size = qmfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = me4.n(qmfVar.size() - size, "Element at index ", " is null.");
                int size3 = qmfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        qmfVar.remove(size3);
                    } else {
                        m6d.h(n);
                        return;
                    }
                }
            } else {
                qmfVar.add(obj);
            }
        }
    }

    @Override
    public final Object h(int i, imf imfVar) {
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
                    return new hmf(zzb);
                }
                return new zbf();
            }
            return new fof(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", w9f.y, "zzh", vbf.class, "zzi", rbf.class, "zzj", icf.class, "zzk", dcf.class});
        }
        return (byte) 1;
    }
}
