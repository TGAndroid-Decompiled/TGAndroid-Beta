package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
public final class yk3 implements RequestDelegate {
    public final byte a = 2;
    public final long b;
    public final uv7 c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object g;

    public yk3(zm3 zm3Var, ze zeVar, qzc qzcVar, tub tubVar, long j, svd svdVar) {
        this.c = zm3Var;
        this.d = zeVar;
        this.e = qzcVar;
        this.f = tubVar;
        this.b = j;
        this.g = svdVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.g;
        TLObject tLObject2 = this.f;
        Object obj2 = this.d;
        Object obj3 = this.e;
        uv7 uv7Var = this.c;
        switch (b) {
            case 0:
                nm.h3(new mk3((zm3) uv7Var, (ze) obj2, tLObject, (qzc) obj3, (tub) tLObject2, this.b, tL_error, (svd) obj));
                return;
            case 1:
                gj7 gj7Var = (gj7) uv7Var;
                Runnable runnable = (Runnable) obj2;
                e eVar = (e) obj3;
                uwd uwdVar = (uwd) tLObject2;
                ti7 ti7Var = (ti7) obj;
                if (tL_error == null) {
                    nm.i3(new tg7(gj7Var, this.b, runnable, (byte) 1), 1000L);
                    return;
                }
                nm.h3(new cf7(gj7Var, tL_error, eVar, uwdVar, (byte) 3));
                if (ti7Var != null) {
                    nm.h3(new vg7(ti7Var, tL_error, (byte) 1));
                    return;
                }
                return;
            default:
                c3b c3bVar = (c3b) uv7Var;
                c3bVar.getClass();
                nm.h3(new mk3(c3bVar, (d21) obj3, (ze) obj2, tLObject, (TL_stars.TL_starGiftUnique) tLObject2, tL_error, this.b, (CharSequence) obj));
                return;
        }
    }

    public yk3(gj7 gj7Var, long j, Runnable runnable, e eVar, uwd uwdVar, ti7 ti7Var) {
        this.c = gj7Var;
        this.b = j;
        this.d = runnable;
        this.e = eVar;
        this.f = uwdVar;
        this.g = ti7Var;
    }

    public yk3(c3b c3bVar, d21 d21Var, ze zeVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, CharSequence charSequence) {
        this.c = c3bVar;
        this.e = d21Var;
        this.d = zeVar;
        this.f = tL_starGiftUnique;
        this.b = j;
        this.g = charSequence;
    }
}
