package defpackage;
public final class xxc implements Runnable {
    public final byte a;
    public final hyc b;

    public xxc(hyc hycVar, byte b) {
        this.a = b;
        this.b = hycVar;
    }

    @Override
    public final void run() {
        vxc j;
        byte b = this.a;
        hyc hycVar = this.b;
        switch (b) {
            case 0:
                hycVar.t0 = false;
                hycVar.h0 = null;
                hycVar.h0();
                return;
            case 1:
                hycVar.R();
                return;
            case 2:
                gyc gycVar = hycVar.h0;
                if (gycVar != null && !hycVar.n0) {
                    if (hycVar.v0) {
                        hycVar.o0 = true;
                        hycVar.i0 = gycVar;
                        hycVar.C0 = Float.NaN;
                        hycVar.F0 = Float.NaN;
                        hycVar.D0 = 0.0f;
                        hycVar.M0 = false;
                        hycVar.E0 = gycVar.i.b;
                        gycVar.q.a(0.0f);
                        gyc gycVar2 = hycVar.h0;
                        fyc fycVar = gycVar2.l;
                        fycVar.d = 260.0f;
                        fycVar.e = 0.58f;
                        fycVar.b = 1.0f;
                        long j2 = hycVar.O0 + 1;
                        hycVar.O0 = j2;
                        gycVar2.I = j2;
                        ml mlVar = gycVar2.c;
                        mlVar.v0 = true;
                        mlVar.w0(false);
                        hycVar.performHapticFeedback(0);
                        hycVar.h0();
                        return;
                    } else if (hycVar.q0 && (j = hycVar.j(gycVar)) != null) {
                        hycVar.T(j);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (hycVar.r0 && hycVar.h0 != null) {
                    hycVar.r0 = false;
                    hycVar.q0 = true;
                    hycVar.removeCallbacks(hycVar.C1);
                    ((zf6) hycVar.d.b).X();
                    hycVar.getParent().requestDisallowInterceptTouchEvent(true);
                    hycVar.performHapticFeedback(4);
                    vxc j3 = hycVar.j(hycVar.h0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    hycVar.h0();
                    return;
                }
                return;
        }
    }
}
