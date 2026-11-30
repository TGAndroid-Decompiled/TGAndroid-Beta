package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class xc4 {
    public final Object a;
    public final TLRPC.Document b;
    public final String c;
    public final byte d;
    public final zc4 e;

    public xc4(zc4 zc4Var, Object obj, TLRPC.Document document, String str, int i) {
        this.e = zc4Var;
        this.a = obj;
        this.b = document;
        this.c = str;
        this.d = i;
    }

    public final void a(defpackage.jc4 r14, long r15, long r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc4.a(jc4, long, long):void");
    }

    public final void b(jc4 jc4Var, int i) {
        int i2;
        Object obj = this.a;
        zc4 zc4Var = this.e;
        ConcurrentHashMap concurrentHashMap = zc4Var.x;
        String str = this.c;
        concurrentHashMap.remove(str);
        zc4.K.d(new nv2(zc4Var, jc4Var.e1, jc4Var, (byte) 28), 0L);
        vo5 vo5Var = zc4Var.F;
        if (vo5Var != null) {
            vo5Var.b.u.remove(str);
            i2 = i;
            hl.d3(new cq1(vo5Var, str, i2, vo5Var.a, (byte) 6));
        } else {
            i2 = i;
        }
        if (this.b != null && (obj instanceof a77) && i2 == 0) {
            yq3 downloadController = zc4Var.getDownloadController();
            a77 a77Var = (a77) obj;
            downloadController.getClass();
            hl.d3(new lh7(downloadController, a77Var, i2, (byte) 22));
            downloadController.getMessagesStorage().a.c(new tq3(downloadController, a77Var, (byte) 0));
        } else if (i2 == -1) {
            LaunchActivity.F(2);
        }
    }

    public final void c(jc4 jc4Var, File file) {
        Object obj = this.a;
        zc4 zc4Var = this.e;
        if (!jc4Var.y && jc4Var.z) {
            zc4.K.d(new nv2(zc4Var, jc4Var.e1, jc4Var, (byte) 28), 0L);
            return;
        }
        jd4 F = zc4.F(obj);
        if (F != null) {
            kd4 kd4Var = zc4Var.getFileLoader().d;
            kd4Var.getClass();
            if (file != null) {
                kd4Var.h(new nv2(kd4Var, file, F, (byte) 29));
            }
        }
        if (obj instanceof a77) {
            a77 a77Var = (a77) obj;
            if (this.b != null && a77Var.P) {
                yq3 downloadController = zc4Var.getDownloadController();
                downloadController.getClass();
                if (a77Var.F0() != null) {
                    hl.d3(new vq3(downloadController, a77Var.F0(), a77Var, (byte) 1));
                }
            }
        }
        if (!jc4Var.y) {
            zc4Var.x.remove(this.c);
            vo5 vo5Var = zc4Var.F;
            if (vo5Var != null) {
                String str = this.c;
                Object obj2 = this.a;
                byte b = this.d;
                vo5Var.b.u.remove(str);
                hl.d3(new g52(vo5Var, file, str, vo5Var.a, obj2, b));
            }
        }
        zc4.K.d(new nv2(zc4Var, jc4Var.e1, jc4Var, (byte) 28), 0L);
    }
}
