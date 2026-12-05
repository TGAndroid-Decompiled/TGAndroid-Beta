package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class xe4 {
    public final Object a;
    public final TLRPC.Document b;
    public final String c;
    public final byte d;
    public final ze4 e;

    public xe4(ze4 ze4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = ze4Var;
        this.a = obj;
        this.b = document;
        this.c = str;
        this.d = i;
    }

    public final void a(defpackage.je4 r14, long r15, long r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xe4.a(je4, long, long):void");
    }

    public final void b(je4 je4Var, int i) {
        int i2;
        Object obj = this.a;
        ze4 ze4Var = this.e;
        ConcurrentHashMap concurrentHashMap = ze4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        ze4.K.c(new dx2(ze4Var, je4Var.e1, je4Var, (byte) 27), 0L);
        uq5 uq5Var = ze4Var.F;
        if (uq5Var != null) {
            uq5Var.b.u.remove(str);
            i2 = i;
            pl.e3(new br1(uq5Var, str, i2, uq5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b != null && (obj instanceof e97) && i2 == 0) {
            os3 downloadController = ze4Var.getDownloadController();
            e97 e97Var = (e97) obj;
            downloadController.getClass();
            pl.e3(new qj7(downloadController, e97Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.b(new js3(downloadController, e97Var, (byte) 0));
        } else if (i2 == -1) {
            LaunchActivity.E(2);
        }
    }

    public final void c(je4 je4Var, File file) {
        Object obj = this.a;
        ze4 ze4Var = this.e;
        if (!je4Var.y && je4Var.z) {
            ze4.K.c(new dx2(ze4Var, je4Var.e1, je4Var, (byte) 27), 0L);
            return;
        }
        kf4 F = ze4.F(obj);
        if (F != null) {
            lf4 lf4Var = ze4Var.getFileLoader().d;
            lf4Var.getClass();
            if (file != null) {
                lf4Var.i(new dx2(lf4Var, file, F, (byte) 28));
            }
        }
        if (obj instanceof e97) {
            e97 e97Var = (e97) obj;
            if (this.b != null && e97Var.P) {
                os3 downloadController = ze4Var.getDownloadController();
                downloadController.getClass();
                if (e97Var.F0() != null) {
                    pl.e3(new ls3(downloadController, e97Var.F0(), e97Var, (byte) 1));
                }
            }
        }
        if (!je4Var.y) {
            ze4Var.x.remove(this.c);
            uq5 uq5Var = ze4Var.F;
            if (uq5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b = this.d;
                uq5Var.b.u.remove(str);
                pl.e3(new l62(uq5Var, file, str, uq5Var.a, obj2, b));
            }
        }
        ze4.K.c(new dx2(ze4Var, je4Var.e1, je4Var, (byte) 27), 0L);
    }
}
