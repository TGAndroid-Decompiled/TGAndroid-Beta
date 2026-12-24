package defpackage;

import java.security.MessageDigest;
import java.util.Arrays;
public final class yx6 implements Runnable {
    public final byte a;
    public final by6 b;
    public final zx6 c;
    public final byte[] d;

    public yx6(by6 by6Var, zx6 zx6Var, byte[] bArr, byte b) {
        this.a = b;
        this.b = by6Var;
        this.c = zx6Var;
        this.d = bArr;
    }

    private final void a() {
        byte[] bArr;
        by6 by6Var = this.b;
        zx6 zx6Var = this.c;
        byte[] bArr2 = this.d;
        synchronized (by6Var) {
            if (!zx6Var.e) {
                return;
            }
            byte[] bArr3 = (byte[]) by6Var.p.get(Long.valueOf(zx6Var.c));
            try {
                bArr = MessageDigest.getInstance("SHA-256").digest(bArr2);
            } catch (Exception unused) {
                bArr = new byte[0];
            }
            if (!Arrays.equals(bArr3, bArr)) {
                by6Var.k = false;
                by6Var.d(zx6Var, "RETRY_CDN_HASH");
                return;
            }
            by6Var.m(zx6Var, bArr2);
        }
    }

    private final void b() {
        by6 by6Var = this.b;
        zx6 zx6Var = this.c;
        byte[] bArr = this.d;
        synchronized (by6Var) {
            if (zx6Var.e) {
                by6Var.i(zx6Var, bArr, false);
            }
        }
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                a();
                return;
            case 1:
                b();
                return;
            default:
                by6 by6Var = this.b;
                zx6 zx6Var = this.c;
                byte[] bArr = this.d;
                synchronized (by6Var) {
                    if (zx6Var.e) {
                        by6Var.i(zx6Var, bArr, true);
                    }
                }
                return;
        }
    }
}
