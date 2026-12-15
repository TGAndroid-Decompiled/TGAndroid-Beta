package defpackage;

import java.io.IOException;
public final class zwe extends xhe {
    private static final zwe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private zye zzh;
    private int zzi;

    static {
        zwe zweVar = new zwe();
        zzb = zweVar;
        xhe.k(zwe.class, zweVar);
    }

    public static zwe n(byte[] bArr, ide ideVar) {
        zwe zweVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            Object obj = (xhe) zweVar.d(4);
            try {
                vqe a = dqe.c.a(obj.getClass());
                ?? obj2 = new Object();
                ideVar.getClass();
                a.a(obj, bArr, 0, length, obj2);
                a.zzf(obj);
                zweVar = obj;
            } catch (oje e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof oje) {
                    throw ((oje) e2.getCause());
                }
                throw new IOException(e2.getMessage(), e2);
            } catch (IndexOutOfBoundsException unused) {
                bbd.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (pte e3) {
                bbd.i(e3.getMessage());
                return null;
            }
        }
        if (zweVar != null && !xhe.c(zweVar, true)) {
            bbd.i(new pte().getMessage());
            return null;
        }
        return zweVar;
    }

    public static void p(zwe zweVar, xze xzeVar) {
        zweVar.zzi = xzeVar.a;
        zweVar.zzd |= 4;
    }

    public static void q(zwe zweVar, zye zyeVar) {
        zweVar.zzh = zyeVar;
        zweVar.zzd |= 2;
    }

    public static void r(zwe zweVar, z3f z3fVar) {
        zweVar.zzf = z3fVar;
        zweVar.zze = 7;
    }

    public static void s(zwe zweVar, x6f x6fVar) {
        zweVar.zzf = x6fVar;
        zweVar.zze = 6;
    }

    public static void t(zwe zweVar, int i) {
        zweVar.zzg = i - 1;
        zweVar.zzd |= 1;
    }

    public static nwe u() {
        return (nwe) zzb.f();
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
                    return new zfe(zzb);
                }
                return new zwe();
            }
            return new pqe(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", t6e.c, "zzh", f2f.class, "zzi", t6e.e, x6f.class, z3f.class});
        }
        return (byte) 1;
    }

    public final z3f o() {
        if (this.zze == 7) {
            return (z3f) this.zzf;
        }
        return z3f.o();
    }
}
