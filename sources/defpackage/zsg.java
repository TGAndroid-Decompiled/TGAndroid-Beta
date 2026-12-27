package defpackage;

import java.io.IOException;
public final class zsg extends ydg {
    private static final zsg zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private zug zzh;
    private int zzi;

    static {
        zsg zsgVar = new zsg();
        zzb = zsgVar;
        ydg.k(zsg.class, zsgVar);
    }

    public static zsg n(byte[] bArr, j9g j9gVar) {
        zsg zsgVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            Object obj = (ydg) zsgVar.d(4);
            try {
                vmg a = dmg.c.a(obj.getClass());
                ?? obj2 = new Object();
                j9gVar.getClass();
                a.a(obj, bArr, 0, length, obj2);
                a.zzf(obj);
                zsgVar = obj;
            } catch (pfg e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof pfg) {
                    throw ((pfg) e2.getCause());
                }
                throw new IOException(e2.getMessage(), e2);
            } catch (IndexOutOfBoundsException unused) {
                yaf.m("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (ppg e3) {
                yaf.m(e3.getMessage());
                return null;
            }
        }
        if (zsgVar != null && !ydg.c(zsgVar, true)) {
            yaf.m(new ppg().getMessage());
            return null;
        }
        return zsgVar;
    }

    public static void p(zsg zsgVar, xvg xvgVar) {
        zsgVar.zzi = xvgVar.a;
        zsgVar.zzd |= 4;
    }

    public static void q(zsg zsgVar, zug zugVar) {
        zsgVar.zzh = zugVar;
        zsgVar.zzd |= 2;
    }

    public static void r(zsg zsgVar, zzg zzgVar) {
        zsgVar.zzf = zzgVar;
        zsgVar.zze = 7;
    }

    public static void s(zsg zsgVar, x2h x2hVar) {
        zsgVar.zzf = x2hVar;
        zsgVar.zze = 6;
    }

    public static void t(zsg zsgVar, int i) {
        zsgVar.zzg = i - 1;
        zsgVar.zzd |= 1;
    }

    public static nsg u() {
        return (nsg) zzb.f();
    }

    @Override
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            return zzb;
                        }
                        throw null;
                    }
                    return new acg(zzb);
                }
                return new zsg();
            }
            return new pmg(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", u2g.c, "zzh", fyg.class, "zzi", u2g.e, x2h.class, zzg.class});
        }
        return (byte) 1;
    }

    public final zzg o() {
        if (this.zze == 7) {
            return (zzg) this.zzf;
        }
        return zzg.o();
    }
}
