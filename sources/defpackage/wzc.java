package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class wzc implements Runnable {
    public final byte a;
    public final j0d b;

    public wzc(j0d j0dVar, byte b) {
        this.a = b;
        this.b = j0dVar;
    }

    @Override
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        j0d j0dVar = this.b;
        switch (b) {
            case 0:
                if (j0dVar.J && (editTextBoldCursor = j0dVar.I) != null && editTextBoldCursor.isAttachedToWindow() && j0dVar.I.hasWindowFocus()) {
                    j0dVar.I.requestFocus();
                    if (ol.F3(j0dVar.I)) {
                        j0dVar.J = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                float f = j0dVar.c0;
                if (f < 1.0f && j0dVar.b0 == null) {
                    mva mvaVar = new mva(new on4(f));
                    j0dVar.b0 = mvaVar;
                    nva nvaVar = new nva(1.0f);
                    nvaVar.a(0.55f);
                    nvaVar.b(65.0f);
                    mvaVar.m = nvaVar;
                    j0dVar.b0.f(0.001f);
                    j0dVar.b0.b(new f20(j0dVar, (byte) 20));
                    j0dVar.b0.a(new fx0(j0dVar, (byte) 15));
                    j0dVar.b0.h();
                    return;
                }
                return;
            case 2:
                j0dVar.e0.setLoading(false);
                return;
            case 3:
                j0dVar.e0.setLoading(false);
                return;
            case 4:
                j0dVar.v0();
                return;
            case 5:
                j0dVar.presentFragment(bw1.ga(j0dVar.f.id));
                return;
            default:
                wt2.v(null, 2131742838, b41.b0(j0dVar), 2131623994, 36);
                return;
        }
    }
}
