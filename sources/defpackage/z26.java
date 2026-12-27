package defpackage;

import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import org.telegram.ui.Components.s;
public final class z26 implements Runnable {
    public final byte a;
    public final s b;

    public z26(s sVar, byte b) {
        this.a = b;
        this.b = sVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s sVar = this.b;
        switch (b) {
            case 0:
                i36 i36Var = sVar.x;
                if (sVar.o0 && sVar.getVisibility() == 0 && !sVar.R(true)) {
                    i36Var.setAlpha(1.0f);
                    i36Var.setScaleX(1.0f);
                    i36Var.setScaleY(1.0f);
                    sVar.K.setAlpha(1.0f);
                    return;
                }
                return;
            case 1:
                x6a x6aVar = sVar.a0;
                if (x6aVar != null && x6aVar.a == 3) {
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    long j = sVar.K0;
                    if (j == 0 || elapsedRealtimeNanos - j >= 70000000) {
                        sVar.d0();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                OvershootInterpolator overshootInterpolator = s.S2;
                sVar.b0();
                return;
            case 3:
                OvershootInterpolator overshootInterpolator2 = s.S2;
                sVar.r();
                return;
            default:
                OvershootInterpolator overshootInterpolator3 = s.S2;
                sVar.E();
                return;
        }
    }
}
