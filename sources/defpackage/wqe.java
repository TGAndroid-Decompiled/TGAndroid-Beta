package defpackage;

import java.io.IOException;
public final class wqe extends nyd {
    private static volatile r8e zzbg;
    private static final wqe zzbir;
    private e0e zzbiq = q9e.c;

    static {
        wqe wqeVar = new wqe();
        zzbir = wqeVar;
        nyd.c(wqe.class, wqeVar);
    }

    public static wqe f() {
        return zzbir;
    }

    public static wqe g(byte[] bArr) {
        nyd nydVar = (nyd) zzbir.a(4);
        try {
            k9e k9eVar = k9e.c;
            k9eVar.getClass();
            k9eVar.a(nydVar.getClass()).c(nydVar, bArr, 0, bArr.length, new Object());
            k9eVar.a(nydVar.getClass()).b(nydVar);
            if (nydVar.zzex == 0) {
                boolean z = true;
                byte byteValue = ((Byte) nydVar.a(1)).byteValue();
                if (byteValue != 1) {
                    if (byteValue == 0) {
                        z = false;
                    } else {
                        z = k9eVar.a(nydVar.getClass()).g(nydVar);
                        nydVar.a(2);
                    }
                }
                if (z) {
                    return (wqe) nydVar;
                }
                throw new IOException(new ks2().getMessage());
            }
            throw new RuntimeException();
        } catch (IOException e) {
            if (e.getCause() instanceof n0e) {
                throw ((n0e) e.getCause());
            }
            throw new IOException(e.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw n0e.a();
        }
    }

    @Override
    public final Object a(int i) {
        r8e r8eVar;
        switch (gre.a[i - 1]) {
            case 1:
                return new wqe();
            case 2:
                return new lyd(zzbir);
            case 3:
                return new w9e(zzbir, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0002\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzbiq", vqe.class});
            case 4:
                return zzbir;
            case 5:
                r8e r8eVar2 = zzbg;
                if (r8eVar2 == null) {
                    synchronized (wqe.class) {
                        r8e r8eVar3 = zzbg;
                        r8eVar = r8eVar3;
                        if (r8eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            r8eVar = obj;
                        }
                    }
                    return r8eVar;
                }
                return r8eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                xad.b();
                break;
        }
        return null;
    }

    public final e0e e() {
        return this.zzbiq;
    }
}
