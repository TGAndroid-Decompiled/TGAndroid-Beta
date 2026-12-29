package defpackage;

import android.opengl.EGLDisplay;
import android.util.SparseArray;
import j$.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
public final class wf1 implements lef {
    public final byte a;
    public final Object b;
    public final Object c;

    public wf1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        boolean z = false;
        switch (this.a) {
            case 0:
                ((m55) ((d57) this.b).b).d((n55) this.c);
                return;
            case 1:
                ((xg3) this.b).b((wg3) this.c, true);
                return;
            case 2:
                wb4 wb4Var = (wb4) this.b;
                if (((nf3) this.c) == wb4Var.e) {
                    wb4Var.y++;
                    wb4Var.v();
                    return;
                }
                return;
            case 3:
                qm4 qm4Var = (qm4) this.b;
                iqb iqbVar = (iqb) this.c;
                if (qm4Var.o == null && !Objects.equals(qm4Var.z, iqbVar)) {
                    iqb iqbVar2 = qm4Var.z;
                    if (iqbVar2 != null && (iqbVar == null || !iqbVar2.a.equals(iqbVar.a))) {
                        Executor executor = qm4Var.i;
                        EGLDisplay eGLDisplay = qm4Var.d;
                        if (qm4Var.B != null) {
                            try {
                                try {
                                    nf3 nf3Var = qm4Var.s;
                                    if (nf3Var != null) {
                                        nf3Var.release();
                                        qm4Var.s = null;
                                    }
                                    agg.m(eGLDisplay, qm4Var.e, qm4Var.f, 1, 1);
                                    agg.l(eGLDisplay, qm4Var.B);
                                } catch (hef e) {
                                    executor.execute(new nj4(qm4Var, e, (byte) 11));
                                } catch (p55 e2) {
                                    executor.execute(new nj4(qm4Var, e2, (byte) 10));
                                }
                            } finally {
                                qm4Var.B = null;
                            }
                        }
                    }
                    iqb iqbVar3 = qm4Var.z;
                    if (iqbVar3 == null || iqbVar == null || iqbVar3.b != iqbVar.b || iqbVar3.c != iqbVar.c || iqbVar3.d != iqbVar.d) {
                        z = true;
                    }
                    qm4Var.y = z;
                    qm4Var.z = iqbVar;
                    return;
                }
                return;
            case 4:
                fs6 fs6Var = (fs6) this.b;
                ype ypeVar = (ype) this.c;
                ((m55) fs6Var.d).c((g55) fs6Var.c, ypeVar.a, ypeVar.b);
                return;
            case 5:
                zq7 zq7Var = ((lie) this.b).e;
                zq7Var.getClass();
                int i = ((n55) this.c).a;
                agg.j();
                cr7 cr7Var = zq7Var.a;
                SparseArray sparseArray = cr7Var.j;
                String str = lbf.a;
                if (sparseArray.indexOfKey(i) >= 0) {
                    z = true;
                }
                wyh.q(z);
                ar7 ar7Var = (ar7) sparseArray.get(i);
                ar7Var.a.a(ar7Var.b);
                sparseArray.remove(i);
                cr7Var.b();
                return;
            default:
                mef mefVar = (mef) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                synchronized (mefVar.e) {
                    mefVar.g = false;
                }
                countDownLatch.countDown();
                return;
        }
    }
}
