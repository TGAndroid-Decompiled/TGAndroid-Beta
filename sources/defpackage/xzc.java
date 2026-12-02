package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class xzc implements Runnable {
    public final byte a;
    public final k0d b;

    public xzc(k0d k0dVar, byte b) {
        this.a = b;
        this.b = k0dVar;
    }

    @Override
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        k0d k0dVar = this.b;
        switch (b) {
            case 0:
                if (k0dVar.J && (editTextBoldCursor = k0dVar.I) != null && editTextBoldCursor.isAttachedToWindow() && k0dVar.I.hasWindowFocus()) {
                    k0dVar.I.requestFocus();
                    if (ol.F3(k0dVar.I)) {
                        k0dVar.J = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                float f = k0dVar.c0;
                if (f < 1.0f && k0dVar.b0 == null) {
                    nva nvaVar = new nva(new pn4(f));
                    k0dVar.b0 = nvaVar;
                    ova ovaVar = new ova(1.0f);
                    ovaVar.a(0.55f);
                    ovaVar.b(65.0f);
                    nvaVar.m = ovaVar;
                    k0dVar.b0.f(0.001f);
                    k0dVar.b0.b(new f20(k0dVar, (byte) 20));
                    k0dVar.b0.a(new fx0(k0dVar, (byte) 15));
                    k0dVar.b0.h();
                    return;
                }
                return;
            case 2:
                k0dVar.e0.setLoading(false);
                return;
            case 3:
                k0dVar.e0.setLoading(false);
                return;
            case 4:
                k0dVar.v0();
                return;
            case 5:
                k0dVar.presentFragment(bw1.ga(k0dVar.f.id));
                return;
            default:
                wt2.v(null, 2131742838, b41.b0(k0dVar), 2131623994, 36);
                return;
        }
    }
}
