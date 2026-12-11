package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
public final class zhf extends isf {
    private static final zhf zzb;
    private int zzd;
    private vjf zze;
    private long zzf;
    private int zzg;
    private qsf zzh;
    private qsf zzi;
    private qsf zzj;
    private qsf zzk;

    static {
        zhf zhfVar = new zhf();
        zzb = zhfVar;
        isf.e(zhf.class, zhfVar);
    }

    public zhf() {
        euf eufVar = euf.d;
        this.zzh = eufVar;
        this.zzi = eufVar;
        this.zzj = eufVar;
        this.zzk = eufVar;
    }

    public static xhf l() {
        return (xhf) zzb.j();
    }

    public static void m(zhf zhfVar, vjf vjfVar) {
        zhfVar.zze = vjfVar;
        zhfVar.zzd |= 1;
    }

    public static void n(zhf zhfVar, long j) {
        zhfVar.zzd |= 2;
        zhfVar.zzf = j;
    }

    public static void o(zhf zhfVar, ArrayList arrayList) {
        qsf qsfVar = zhfVar.zzh;
        if (!((yqf) qsfVar).a) {
            qsfVar = isf.b(qsfVar);
            zhfVar.zzh = qsfVar;
        }
        Charset charset = rsf.a;
        if (qsfVar instanceof ArrayList) {
            ((ArrayList) qsfVar).ensureCapacity(arrayList.size() + qsfVar.size());
        }
        int size = qsfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = ah4.n(qsfVar.size() - size, "Element at index ", " is null.");
                int size3 = qsfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        qsfVar.remove(size3);
                    } else {
                        t8d.i(n);
                        return;
                    }
                }
            } else {
                qsfVar.add(obj);
            }
        }
    }

    public static void p(zhf zhfVar, ArrayList arrayList) {
        qsf qsfVar = zhfVar.zzi;
        if (!((yqf) qsfVar).a) {
            qsfVar = isf.b(qsfVar);
            zhfVar.zzi = qsfVar;
        }
        Charset charset = rsf.a;
        if (qsfVar instanceof ArrayList) {
            ((ArrayList) qsfVar).ensureCapacity(arrayList.size() + qsfVar.size());
        }
        int size = qsfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = ah4.n(qsfVar.size() - size, "Element at index ", " is null.");
                int size3 = qsfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        qsfVar.remove(size3);
                    } else {
                        t8d.i(n);
                        return;
                    }
                }
            } else {
                qsfVar.add(obj);
            }
        }
    }

    public static void q(zhf zhfVar, ArrayList arrayList) {
        qsf qsfVar = zhfVar.zzj;
        if (!((yqf) qsfVar).a) {
            qsfVar = isf.b(qsfVar);
            zhfVar.zzj = qsfVar;
        }
        Charset charset = rsf.a;
        if (qsfVar instanceof ArrayList) {
            ((ArrayList) qsfVar).ensureCapacity(arrayList.size() + qsfVar.size());
        }
        int size = qsfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = ah4.n(qsfVar.size() - size, "Element at index ", " is null.");
                int size3 = qsfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        qsfVar.remove(size3);
                    } else {
                        t8d.i(n);
                        return;
                    }
                }
            } else {
                qsfVar.add(obj);
            }
        }
    }

    public static void r(zhf zhfVar, ArrayList arrayList) {
        qsf qsfVar = zhfVar.zzk;
        if (!((yqf) qsfVar).a) {
            qsfVar = isf.b(qsfVar);
            zhfVar.zzk = qsfVar;
        }
        Charset charset = rsf.a;
        if (qsfVar instanceof ArrayList) {
            ((ArrayList) qsfVar).ensureCapacity(arrayList.size() + qsfVar.size());
        }
        int size = qsfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = ah4.n(qsfVar.size() - size, "Element at index ", " is null.");
                int size3 = qsfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        qsfVar.remove(size3);
                    } else {
                        t8d.i(n);
                        return;
                    }
                }
            } else {
                qsfVar.add(obj);
            }
        }
    }

    @Override
    public final Object h(int i, isf isfVar) {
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
                    return new hsf(zzb);
                }
                return new zhf();
            }
            return new fuf(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", wff.y, "zzh", vhf.class, "zzi", shf.class, "zzj", iif.class, "zzk", dif.class});
        }
        return (byte) 1;
    }
}
