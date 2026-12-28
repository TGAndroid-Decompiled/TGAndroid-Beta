package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class xna implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public xna(c3b c3bVar, Runnable runnable, d21 d21Var, TwoStepVerificationActivity twoStepVerificationActivity) {
        this.a = (byte) 15;
        this.b = runnable;
        this.c = d21Var;
        this.d = twoStepVerificationActivity;
    }

    private final void a() {
        ycb ycbVar = (ycb) this.b;
        ccd ccdVar = (ccd) this.d;
        String str = ((r2e) this.c).q;
        zcb zcbVar = ycbVar.a;
        String str2 = zcbVar.V;
        ck9 ck9Var = zcbVar.e;
        if (str.equals(str2)) {
            ycbVar.a();
            ((g1f) ck9Var.c).h.getProgressDrawable().e = false;
            zcbVar.R = 0;
            ck9Var.p(true);
            zcbVar.I.addAll(ccdVar.sets);
            zcbVar.f();
        }
    }

    private final void b() {
        deb debVar = (deb) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        int i = debVar.a;
        debVar.R = true;
        boolean d = emb.d(hqb.boolTrue, tLObject);
        int i2 = yv7.e3;
        if (d) {
            debVar.S = null;
            yv7.f(i).k(i2, new Object[0]);
        } else if (tLObject instanceof rhd) {
            debVar.S = new iz(1, ((rhd) tLObject).count_remains, -1L);
            yv7.f(i).k(i2, new Object[0]);
        } else {
            debVar.m(tL_error);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xna.run():void");
    }

    public xna(byte b, Object obj, Object obj2, String str) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = str;
    }

    public xna(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
