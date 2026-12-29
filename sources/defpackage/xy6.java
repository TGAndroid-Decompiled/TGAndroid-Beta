package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xy6 implements RequestDelegate {
    public final byte a;
    public final zz6 b;
    public final byte c;

    public xy6(zz6 zz6Var, int i, byte b) {
        this.a = b;
        this.b = zz6Var;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ArrayList<TLRPC.Document> arrayList = null;
        switch (this.a) {
            case 0:
                zz6 zz6Var = this.b;
                Long[] lArr = zz6Var.J0;
                Long valueOf = Long.valueOf(System.currentTimeMillis() / 1000);
                byte b = this.c;
                lArr[b] = valueOf;
                if (tLObject instanceof f6d) {
                    zz6Var.L0[b] = false;
                    return;
                } else if (tLObject instanceof e6d) {
                    e6d e6dVar = (e6d) tLObject;
                    zz6Var.H0[b] = e6dVar.hash;
                    zz6Var.I0[b] = e6dVar.statuses;
                    zz6Var.getMessagesStorage().a.b(new lg4(zz6Var, b, e6dVar, (byte) 7));
                    nm.h3(new mz6(zz6Var, (byte) 2));
                    return;
                } else {
                    return;
                }
            case 1:
                if (tLObject instanceof ggd) {
                    arrayList = ((ggd) tLObject).gifs;
                }
                this.b.B1(this.c, arrayList, true, 0, true);
                return;
            default:
                byte b2 = this.c;
                if (b2 != 3 && b2 != 7) {
                    if (b2 == 2) {
                        if (tLObject instanceof ped) {
                            arrayList = ((ped) tLObject).stickers;
                        }
                    } else if (tLObject instanceof yfd) {
                        arrayList = ((yfd) tLObject).stickers;
                    }
                } else if (tLObject instanceof ygd) {
                    arrayList = ((ygd) tLObject).stickers;
                }
                this.b.B1(b2, arrayList, false, 0, true);
                return;
        }
    }
}
