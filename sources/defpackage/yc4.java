package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class yc4 {
    public final Object a;
    public final TLRPC.Document b;
    public final String c;
    public final byte d;
    public final ad4 e;

    public yc4(ad4 ad4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = ad4Var;
        this.a = obj;
        this.b = document;
        this.c = str;
        this.d = i;
    }

    public final void a(defpackage.kc4 r14, long r15, long r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc4.a(kc4, long, long):void");
    }

    public final void b(kc4 kc4Var, int i) {
        int i2;
        Object obj = this.a;
        ad4 ad4Var = this.e;
        ConcurrentHashMap concurrentHashMap = ad4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        ad4.K.d(new iw2(ad4Var, kc4Var.e1, kc4Var, (byte) 28), 0L);
        mo5 mo5Var = ad4Var.F;
        if (mo5Var != null) {
            mo5Var.b.u.remove(str);
            i2 = i;
            hm.c3(new ar1(mo5Var, str, i2, mo5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b != null && (obj instanceof s67) && i2 == 0) {
            sr3 downloadController = ad4Var.getDownloadController();
            s67 s67Var = (s67) obj;
            downloadController.getClass();
            hm.c3(new eh7(downloadController, s67Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.c(new nr3(downloadController, s67Var, (byte) 0));
        } else if (i2 == -1) {
            LaunchActivity.F(2);
        }
    }

    public final void c(kc4 kc4Var, File file) {
        Object obj = this.a;
        ad4 ad4Var = this.e;
        if (!kc4Var.y && kc4Var.z) {
            ad4.K.d(new iw2(ad4Var, kc4Var.e1, kc4Var, (byte) 28), 0L);
            return;
        }
        kd4 E = ad4.E(obj);
        if (E != null) {
            ld4 ld4Var = ad4Var.getFileLoader().d;
            ld4Var.getClass();
            if (file != null) {
                ld4Var.h(new iw2(ld4Var, file, E, (byte) 29));
            }
        }
        if (obj instanceof s67) {
            s67 s67Var = (s67) obj;
            if (this.b != null && s67Var.P) {
                sr3 downloadController = ad4Var.getDownloadController();
                downloadController.getClass();
                if (s67Var.F0() != null) {
                    hm.c3(new pr3(downloadController, s67Var.F0(), s67Var, (byte) 1));
                }
            }
        }
        if (!kc4Var.y) {
            ad4Var.x.remove(this.c);
            mo5 mo5Var = ad4Var.F;
            if (mo5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b = this.d;
                mo5Var.b.u.remove(str);
                hm.c3(new c62(mo5Var, file, str, mo5Var.a, obj2, b));
            }
        }
        ad4.K.d(new iw2(ad4Var, kc4Var.e1, kc4Var, (byte) 28), 0L);
    }
}
