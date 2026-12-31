package defpackage;

import android.opengl.EGLDisplay;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
public final class ze3 implements omf {
    public final byte a;
    public final gf3 b;

    public ze3(gf3 gf3Var, byte b) {
        this.a = b;
        this.b = gf3Var;
    }

    @Override
    public final void run() {
        boolean z;
        long j;
        byte b = this.a;
        gf3 gf3Var = this.b;
        switch (b) {
            case 0:
                dk4 dk4Var = gf3Var.k;
                nf9 nf9Var = gf3Var.v;
                String str = pjf.a;
                if (nf9Var.j == 0) {
                    z = true;
                } else {
                    z = false;
                }
                uye[] uyeVarArr = nf9Var.i;
                if (z) {
                    j = -9223372036854775807L;
                } else {
                    j = uyeVarArr[0].b;
                }
                ConcurrentLinkedQueue concurrentLinkedQueue = dk4Var.k;
                dk4Var.A = j;
                for (int i = 0; i < concurrentLinkedQueue.size(); i++) {
                    dk4Var.u.E(((uye) concurrentLinkedQueue.remove()).a);
                }
                if (nf9Var.j != 0) {
                    uye uyeVar = uyeVarArr[0];
                    nf9Var.c.F(uyeVar.a, uyeVar.b);
                    if (nf9Var.j > 1) {
                        uye uyeVar2 = uyeVarArr[1];
                        nf9Var.c.F(uyeVar2.a, uyeVar2.b);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                gf3Var.c();
                return;
            case 2:
                EGLDisplay eGLDisplay = gf3Var.e;
                m25 m25Var = gf3Var.c;
                boolean z2 = gf3Var.d;
                ArrayList arrayList = gf3Var.l;
                try {
                    try {
                        gf3Var.f.d();
                        nf9 nf9Var2 = gf3Var.v;
                        if (nf9Var2 != null) {
                            nf9Var2.release();
                        }
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((s25) arrayList.get(i2)).release();
                        }
                        gf3Var.k.release();
                    } catch (Exception e) {
                        log.e("DefaultFrameProcessor", "Error releasing shader program", e);
                    }
                    if (z2) {
                        try {
                            m25Var.M(eGLDisplay);
                            return;
                        } catch (v25 e2) {
                            log.e("DefaultFrameProcessor", "Error releasing GL objects", e2);
                            return;
                        }
                    }
                    return;
                } catch (Throwable th) {
                    if (z2) {
                        try {
                            m25Var.M(eGLDisplay);
                        } catch (v25 e3) {
                            log.e("DefaultFrameProcessor", "Error releasing GL objects", e3);
                        }
                    }
                    throw th;
                }
            default:
                int i3 = gf3.z;
                gf3Var.c();
                return;
        }
    }
}
