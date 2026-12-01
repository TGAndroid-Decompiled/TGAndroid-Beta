package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class xyc implements Runnable {
    public final byte a;
    public final kzc b;

    public xyc(kzc kzcVar, byte b) {
        this.a = b;
        this.b = kzcVar;
    }

    @Override
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        kzc kzcVar = this.b;
        switch (b) {
            case 0:
                if (kzcVar.J && (editTextBoldCursor = kzcVar.I) != null && editTextBoldCursor.isAttachedToWindow() && kzcVar.I.hasWindowFocus()) {
                    kzcVar.I.requestFocus();
                    if (gl.F3(kzcVar.I)) {
                        kzcVar.J = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                float f = kzcVar.c0;
                if (f < 1.0f && kzcVar.b0 == null) {
                    qua quaVar = new qua(new vm4(f));
                    kzcVar.b0 = quaVar;
                    rua ruaVar = new rua(1.0f);
                    ruaVar.a(0.55f);
                    ruaVar.b(65.0f);
                    quaVar.m = ruaVar;
                    kzcVar.b0.f(0.001f);
                    kzcVar.b0.b(new s10(kzcVar, (byte) 20));
                    kzcVar.b0.a(new tw0(kzcVar, (byte) 15));
                    kzcVar.b0.h();
                    return;
                }
                return;
            case 2:
                kzcVar.e0.setLoading(false);
                return;
            case 3:
                kzcVar.e0.setLoading(false);
                return;
            case 4:
                kzcVar.u0();
                return;
            case 5:
                kzcVar.presentFragment(ov1.fa(kzcVar.f.id));
                return;
            default:
                et2.u(null, 2131742844, p31.b0(kzcVar), 2131623994, 36);
                return;
        }
    }
}
