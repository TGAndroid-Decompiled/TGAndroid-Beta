package defpackage;
public final class yxc implements Runnable {
    public final byte a;
    public final iyc b;

    public yxc(iyc iycVar, byte b) {
        this.a = b;
        this.b = iycVar;
    }

    @Override
    public final void run() {
        wxc j;
        byte b = this.a;
        iyc iycVar = this.b;
        switch (b) {
            case 0:
                iycVar.t0 = false;
                iycVar.h0 = null;
                iycVar.h0();
                return;
            case 1:
                iycVar.R();
                return;
            case 2:
                hyc hycVar = iycVar.h0;
                if (hycVar != null && !iycVar.n0) {
                    if (iycVar.v0) {
                        iycVar.o0 = true;
                        iycVar.i0 = hycVar;
                        iycVar.C0 = Float.NaN;
                        iycVar.F0 = Float.NaN;
                        iycVar.D0 = 0.0f;
                        iycVar.M0 = false;
                        iycVar.E0 = hycVar.i.b;
                        hycVar.q.a(0.0f);
                        hyc hycVar2 = iycVar.h0;
                        gyc gycVar = hycVar2.l;
                        gycVar.d = 260.0f;
                        gycVar.e = 0.58f;
                        gycVar.b = 1.0f;
                        long j2 = iycVar.O0 + 1;
                        iycVar.O0 = j2;
                        hycVar2.I = j2;
                        ml mlVar = hycVar2.c;
                        mlVar.v0 = true;
                        mlVar.w0(false);
                        iycVar.performHapticFeedback(0);
                        iycVar.h0();
                        return;
                    } else if (iycVar.q0 && (j = iycVar.j(hycVar)) != null) {
                        iycVar.T(j);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                if (iycVar.r0 && iycVar.h0 != null) {
                    iycVar.r0 = false;
                    iycVar.q0 = true;
                    iycVar.removeCallbacks(iycVar.C1);
                    ((yf6) iycVar.d.b).X();
                    iycVar.getParent().requestDisallowInterceptTouchEvent(true);
                    iycVar.performHapticFeedback(4);
                    wxc j3 = iycVar.j(iycVar.h0);
                    if (j3 != null) {
                        j3.o();
                        j3.animate().scaleX(0.94f).scaleY(0.94f).setDuration(100L).start();
                    }
                    iycVar.h0();
                    return;
                }
                return;
        }
    }
}
