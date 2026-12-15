package defpackage;

import java.io.IOException;
public final class xwe extends vhe {
    private static final xwe zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private xye zzh;
    private int zzi;

    static {
        xwe xweVar = new xwe();
        zzb = xweVar;
        vhe.k(xwe.class, xweVar);
    }

    public static xwe n(byte[] bArr, gde gdeVar) {
        xwe xweVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            Object obj = (vhe) xweVar.d(4);
            try {
                tqe a = bqe.c.a(obj.getClass());
                ?? obj2 = new Object();
                gdeVar.getClass();
                a.a(obj, bArr, 0, length, obj2);
                a.zzf(obj);
                xweVar = obj;
            } catch (mje e) {
                throw e;
            } catch (IOException e2) {
                if (e2.getCause() instanceof mje) {
                    throw ((mje) e2.getCause());
                }
                throw new IOException(e2.getMessage(), e2);
            } catch (IndexOutOfBoundsException unused) {
                zad.i("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (nte e3) {
                zad.i(e3.getMessage());
                return null;
            }
        }
        if (xweVar != null && !vhe.c(xweVar, true)) {
            zad.i(new nte().getMessage());
            return null;
        }
        return xweVar;
    }

    public static void p(xwe xweVar, vze vzeVar) {
        xweVar.zzi = vzeVar.a;
        xweVar.zzd |= 4;
    }

    public static void q(xwe xweVar, xye xyeVar) {
        xweVar.zzh = xyeVar;
        xweVar.zzd |= 2;
    }

    public static void r(xwe xweVar, x3f x3fVar) {
        xweVar.zzf = x3fVar;
        xweVar.zze = 7;
    }

    public static void s(xwe xweVar, v6f v6fVar) {
        xweVar.zzf = v6fVar;
        xweVar.zze = 6;
    }

    public static void t(xwe xweVar, int i) {
        xweVar.zzg = i - 1;
        xweVar.zzd |= 1;
    }

    public static lwe u() {
        return (lwe) zzb.f();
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
                    return new xfe(zzb);
                }
                return new xwe();
            }
            return new nqe(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", r6e.c, "zzh", d2f.class, "zzi", r6e.e, v6f.class, x3f.class});
        }
        return (byte) 1;
    }

    public final x3f o() {
        if (this.zze == 7) {
            return (x3f) this.zzf;
        }
        return x3f.o();
    }
}
