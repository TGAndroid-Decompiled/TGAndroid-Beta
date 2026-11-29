package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class xwc implements Runnable {
    public final byte a;
    public final jxc b;

    public xwc(jxc jxcVar, byte b) {
        this.a = b;
        this.b = jxcVar;
    }

    @Override
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        jxc jxcVar = this.b;
        switch (b) {
            case 0:
                if (jxcVar.J && (editTextBoldCursor = jxcVar.I) != null && editTextBoldCursor.isAttachedToWindow() && jxcVar.I.hasWindowFocus()) {
                    jxcVar.I.requestFocus();
                    if (hm.E3(jxcVar.I)) {
                        jxcVar.J = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                float f = jxcVar.c0;
                if (f < 1.0f && jxcVar.b0 == null) {
                    qsa qsaVar = new qsa(new bm4(f));
                    jxcVar.b0 = qsaVar;
                    rsa rsaVar = new rsa(1.0f);
                    rsaVar.a(0.55f);
                    rsaVar.b(65.0f);
                    qsaVar.m = rsaVar;
                    jxcVar.b0.f(0.001f);
                    jxcVar.b0.b(new h20(jxcVar, (byte) 21));
                    jxcVar.b0.a(new hx0(jxcVar, (byte) 14));
                    jxcVar.b0.h();
                    return;
                }
                return;
            case 2:
                jxcVar.e0.setLoading(false);
                return;
            case 3:
                jxcVar.e0.setLoading(false);
                return;
            case 4:
                jxcVar.v0();
                return;
            case 5:
                jxcVar.presentFragment(zv1.ha(jxcVar.f.id));
                return;
            default:
                ht2.v(null, 2131742820, d41.b0(jxcVar), 2131623994, 36);
                return;
        }
    }
}
