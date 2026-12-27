package defpackage;

import android.os.SystemClock;
import android.view.Choreographer;
import j$.util.Objects;
import org.telegram.ui.Components.l;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;
public final class x12 implements Choreographer.FrameCallback {
    public final byte a;
    public final Object b;

    public x12(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void doFrame(long j) {
        boolean z;
        boolean z2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t12 t12Var = ((l) obj).n1.R3;
                Objects.requireNonNull(t12Var);
                an.h3(new tq1(t12Var, (byte) 19));
                return;
            case 1:
                n05 n05Var = (n05) obj;
                if (n05Var.J.get()) {
                    long j2 = n05Var.b;
                    if (j2 == 0) {
                        n05Var.b = j;
                    } else {
                        int i = ((j - j2) > 1000000000L ? 1 : ((j - j2) == 1000000000L ? 0 : -1));
                        int i2 = n05Var.a;
                        if (i >= 0) {
                            n05Var.c = i2;
                            n05Var.f = n05Var.e.getAndSet(0);
                            n05Var.a = 0;
                            n05Var.b = j;
                        } else {
                            n05Var.a = i2 + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(n05Var.d);
                    return;
                }
                return;
            case 2:
                vx6 vx6Var = (vx6) obj;
                vx6Var.j = false;
                vx6Var.e();
                return;
            case 3:
                ((Runnable) obj).run();
                return;
            case 4:
                ((RenderSynchronizer) obj).onDisplayRefreshCycleBegin(j);
                return;
            default:
                z zVar = (z) obj;
                zVar.J = false;
                long j3 = zVar.v;
                if (!zVar.A && j3 != 0 && zVar.o.compareAndSet(false, true)) {
                    if (zVar.L && (zVar.r.getAndSet(false) | zVar.q.get())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (zVar.L && zVar.p.getAndSet(false)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        zVar.c0 = j;
                    }
                    zVar.Z = SystemClock.uptimeMillis();
                    if (!zVar.a0) {
                        zVar.a0 = true;
                        zVar.a.postDelayed(zVar.b0, 5000L);
                    }
                    zVar.c.j(j3, ((float) (j - zVar.m)) / 1000000.0f, z2, z, zVar.n.getAndSet(false));
                    return;
                }
                return;
        }
    }
}
