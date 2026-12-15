package defpackage;

import java.io.IOException;
public final class vwe extends the {
    private static final vwe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private vye zzh;
    private int zzi;

    static {
        vwe vweVar = new vwe();
        zzb = vweVar;
        the.k(vwe.class, vweVar);
    }

    public static vwe n(byte[] bArr, ede edeVar) {
        vwe vweVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            Object obj = (the) vweVar.d(4);
            try {
                rqe a = zpe.c.a(obj.getClass());
                ?? obj2 = new Object();
                edeVar.getClass();
                a.a(obj, bArr, 0, length, obj2);
                a.zzf(obj);
                vweVar = obj;
            } catch (kje e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof kje) {
                    throw ((kje) e2.getCause());
                }
                throw new IOException(e2.getMessage(), e2);
            } catch (IndexOutOfBoundsException unused) {
                xad.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (lte e3) {
                xad.i(e3.getMessage());
                return null;
            }
        }
        if (vweVar != null && !the.c(vweVar, true)) {
            xad.i(new lte().getMessage());
            return null;
        }
        return vweVar;
    }

    public static void p(vwe vweVar, tze tzeVar) {
        vweVar.zzi = tzeVar.a;
        vweVar.zzd |= 4;
    }

    public static void q(vwe vweVar, vye vyeVar) {
        vweVar.zzh = vyeVar;
        vweVar.zzd |= 2;
    }

    public static void r(vwe vweVar, v3f v3fVar) {
        vweVar.zzf = v3fVar;
        vweVar.zze = 7;
    }

    public static void s(vwe vweVar, t6f t6fVar) {
        vweVar.zzf = t6fVar;
        vweVar.zze = 6;
    }

    public static void t(vwe vweVar, int i) {
        vweVar.zzg = i - 1;
        vweVar.zzd |= 1;
    }

    public static jwe u() {
        return (jwe) zzb.f();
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
                    return new vfe(zzb);
                }
                return new vwe();
            }
            return new lqe(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", p6e.c, "zzh", b2f.class, "zzi", p6e.e, t6f.class, v3f.class});
        }
        return (byte) 1;
    }

    public final v3f o() {
        if (this.zze == 7) {
            return (v3f) this.zzf;
        }
        return v3f.o();
    }
}
