package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class w55 implements Runnable {
    public final fkc E;
    public final a95 F;
    public final byte a;
    public final c b;
    public final String c;
    public final fkc d;
    public final TL_wallet.nftItem e;
    public final String f;
    public final String h;
    public final byte[] n;
    public final long r;
    public final t65 s;
    public final a95 w;
    public final TLRPC.User x;
    public final String y;

    public w55(c cVar, String str, fkc fkcVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, t65 t65Var, a95 a95Var, TLRPC.User user, String str4, fkc fkcVar2, a95 a95Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = fkcVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = t65Var;
        this.w = a95Var;
        this.x = user;
        this.y = str4;
        this.E = fkcVar2;
        this.F = a95Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                fkc fkcVar = this.d;
                w55 w55Var = new w55(cVar, str, fkcVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.E, this.F, (byte) 1);
                if (cVar.V() && !cVar.U()) {
                    c.S("send " + str + ": asking passcode");
                    e S = LaunchActivity.S();
                    if (S == 0) {
                        fkcVar.a("PASSCODE_FAILED");
                        return;
                    }
                    ?? obj = new Object();
                    obj.a = true;
                    boolean[] zArr = {false};
                    k65 k65Var = new k65(zArr, fkcVar);
                    k65Var.W = new vh4(zArr, w55Var, (byte) 18);
                    S.showAsSheet(k65Var, obj);
                    return;
                }
                w55Var.run();
                return;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.S(sb.toString());
                final c cVar2 = this.b;
                final fkc fkcVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final t65 t65Var = this.s;
                final a95 a95Var = this.w;
                final TLRPC.User user = this.x;
                final String str5 = this.y;
                final fkc fkcVar3 = this.E;
                final a95 a95Var2 = this.F;
                cVar2.F(false, true, true, new yjc() {
                    @Override
                    public final void a(java.lang.Object r38, java.lang.Object r39) {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.y55.a(java.lang.Object, java.lang.Object):void");
                    }
                });
                return;
        }
    }
}
