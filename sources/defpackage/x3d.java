package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class x3d implements Runnable {
    public final byte a;
    public final j4d b;

    public x3d(j4d j4dVar, byte b) {
        this.a = b;
        this.b = j4dVar;
    }

    @Override
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        j4d j4dVar = this.b;
        switch (b) {
            case 0:
                if (j4dVar.J && (editTextBoldCursor = j4dVar.I) != null && editTextBoldCursor.isAttachedToWindow() && j4dVar.I.hasWindowFocus()) {
                    j4dVar.I.requestFocus();
                    if (bm.H3(j4dVar.I)) {
                        j4dVar.J = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                float f = j4dVar.c0;
                if (f < 1.0f && j4dVar.b0 == null) {
                    jza jzaVar = new jza(new so4(f));
                    j4dVar.b0 = jzaVar;
                    kza kzaVar = new kza(1.0f);
                    kzaVar.a(0.55f);
                    kzaVar.b(65.0f);
                    jzaVar.m = kzaVar;
                    j4dVar.b0.f(0.001f);
                    j4dVar.b0.b(new p20(j4dVar, (byte) 20));
                    j4dVar.b0.a(new qx0(j4dVar, (byte) 15));
                    j4dVar.b0.h();
                    return;
                }
                return;
            case 2:
                j4dVar.e0.setLoading(false);
                return;
            case 3:
                j4dVar.e0.setLoading(false);
                return;
            case 4:
                j4dVar.w0();
                return;
            case 5:
                j4dVar.presentFragment(gw1.da(j4dVar.f.id));
                return;
            default:
                zu2.u(null, 2131742754, m41.b0(j4dVar), 2131623994, 36);
                return;
        }
    }
}
