package defpackage;

import org.telegram.ui.Components.EditTextBoldCursor;
public final class yfd implements Runnable {
    public final byte a;
    public final kgd b;

    public yfd(kgd kgdVar, byte b) {
        this.a = b;
        this.b = kgdVar;
    }

    @Override
    public final void run() {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        kgd kgdVar = this.b;
        switch (b) {
            case 0:
                if (kgdVar.M && (editTextBoldCursor = kgdVar.L) != null && editTextBoldCursor.isAttachedToWindow() && kgdVar.L.hasWindowFocus()) {
                    kgdVar.L.requestFocus();
                    if (cn.I3(kgdVar.L)) {
                        kgdVar.M = false;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                float f = kgdVar.f0;
                if (f < 1.0f && kgdVar.e0 == null) {
                    h8b h8bVar = new h8b(new rt4(f));
                    kgdVar.e0 = h8bVar;
                    i8b i8bVar = new i8b(1.0f);
                    i8bVar.a(0.55f);
                    i8bVar.b(65.0f);
                    h8bVar.m = i8bVar;
                    kgdVar.e0.f(0.001f);
                    kgdVar.e0.b(new a40(kgdVar, (byte) 20));
                    kgdVar.e0.a(new cz0(kgdVar, (byte) 15));
                    kgdVar.e0.h();
                    return;
                }
                return;
            case 2:
                kgdVar.h0.setLoading(false);
                return;
            case 3:
                kgdVar.h0.setLoading(false);
                return;
            case 4:
                kgdVar.D0();
                return;
            case 5:
                kgdVar.presentFragment(wx1.oa(kgdVar.f.id));
                return;
            default:
                yw2.v(null, 2131742645, b61.b0(kgdVar), 2131623994, 36);
                return;
        }
    }
}
