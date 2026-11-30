package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class wxc implements Runnable {
    public final byte a;
    public final kyc b;

    public wxc(kyc kycVar, byte b) {
        this.a = b;
        this.b = kycVar;
    }

    @Override
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        kyc kycVar = this.b;
        switch (b) {
            case 0:
                if (kycVar.J && (editTextBoldCursor = kycVar.I) != null && editTextBoldCursor.isAttachedToWindow() && kycVar.I.hasWindowFocus()) {
                    kycVar.I.requestFocus();
                    if (hl.F3(kycVar.I)) {
                        kycVar.J = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                float f = kycVar.c0;
                if (f < 1.0f && kycVar.b0 == null) {
                    pta ptaVar = new pta(new yl4(f));
                    kycVar.b0 = ptaVar;
                    qta qtaVar = new qta(1.0f);
                    qtaVar.a(0.55f);
                    qtaVar.b(65.0f);
                    ptaVar.m = qtaVar;
                    kycVar.b0.f(0.001f);
                    kycVar.b0.b(new h10(kycVar, (byte) 21));
                    kycVar.b0.a(new iw0(kycVar, (byte) 14));
                    kycVar.b0.h();
                    return;
                }
                return;
            case 2:
                kycVar.e0.setLoading(false);
                return;
            case 3:
                kycVar.e0.setLoading(false);
                return;
            case 4:
                kycVar.u0();
                return;
            case 5:
                kycVar.presentFragment(cv1.fa(kycVar.f.id));
                return;
            default:
                ls2.u(null, 2131742844, e31.b0(kycVar), 2131623994, 36);
                return;
        }
    }
}
