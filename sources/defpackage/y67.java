package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class y67 implements RequestDelegate {
    public final byte a = 0;
    public final boolean b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public y67(g77 g77Var, boolean z, x67 x67Var, String str, boolean z2) {
        this.d = g77Var;
        this.b = z;
        this.e = x67Var;
        this.f = str;
        this.c = z2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                g77 g77Var = (g77) obj3;
                g77Var.getClass();
                bm.f3(new gx6(g77Var, this.b, (x67) obj2, (String) obj, tL_error, tLObject, this.c));
                return;
            default:
                p4b p4bVar = (p4b) obj3;
                p4bVar.getClass();
                bm.f3(new gx6(p4bVar, tLObject, this.b, (TLRPC.Document) obj2, this.c, tL_error, (TL_stars.saveStarGift) obj));
                return;
        }
    }

    public y67(p4b p4bVar, boolean z, TLRPC.Document document, boolean z2, TL_stars.saveStarGift savestargift) {
        this.d = p4bVar;
        this.b = z;
        this.e = document;
        this.c = z2;
        this.f = savestargift;
    }
}
