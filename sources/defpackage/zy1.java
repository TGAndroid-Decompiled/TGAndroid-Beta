package defpackage;

import android.os.SystemClock;
import android.view.Choreographer;
import j$.util.Objects;
import org.telegram.ui.Components.l;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;
public final class zy1 implements Choreographer.FrameCallback {
    public final byte a;
    public final Object b;

    public zy1(Object obj, byte b) {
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
                vy1 vy1Var = ((l) obj).n1.R3;
                Objects.requireNonNull(vy1Var);
                pm.h3(new ro1(vy1Var, (byte) 19));
                return;
            case 1:
                yt4 yt4Var = (yt4) obj;
                if (yt4Var.J.get()) {
                    long j2 = yt4Var.b;
                    if (j2 == 0) {
                        yt4Var.b = j;
                    } else {
                        int i = ((j - j2) > 1000000000L ? 1 : ((j - j2) == 1000000000L ? 0 : -1));
                        int i2 = yt4Var.a;
                        if (i >= 0) {
                            yt4Var.c = i2;
                            yt4Var.f = yt4Var.e.getAndSet(0);
                            yt4Var.a = 0;
                            yt4Var.b = j;
                        } else {
                            yt4Var.a = i2 + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(yt4Var.d);
                    return;
                }
                return;
            case 2:
                lo6 lo6Var = (lo6) obj;
                lo6Var.j = false;
                lo6Var.e();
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
