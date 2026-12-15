package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class y75 implements Runnable {
    public final xmc E;
    public final db5 F;
    public final byte a;
    public final c b;
    public final String c;
    public final xmc d;
    public final TL_wallet.nftItem e;
    public final String f;
    public final String h;
    public final byte[] n;
    public final long r;
    public final w85 s;
    public final db5 w;
    public final TLRPC.User x;
    public final String y;

    public y75(c cVar, String str, xmc xmcVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, w85 w85Var, db5 db5Var, TLRPC.User user, String str4, xmc xmcVar2, db5 db5Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = xmcVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = w85Var;
        this.w = db5Var;
        this.x = user;
        this.y = str4;
        this.E = xmcVar2;
        this.F = db5Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                xmc xmcVar = this.d;
                y75 y75Var = new y75(cVar, str, xmcVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.E, this.F, (byte) 1);
                if (cVar.V() && !cVar.U()) {
                    c.S("send " + str + ": asking passcode");
                    e S = LaunchActivity.S();
                    if (S == 0) {
                        xmcVar.a("PASSCODE_FAILED");
                        return;
                    }
                    ?? obj = new Object();
                    obj.a = true;
                    boolean[] zArr = {false};
                    n85 n85Var = new n85(zArr, xmcVar);
                    n85Var.W = new ri4(zArr, y75Var, (byte) 20);
                    S.showAsSheet(n85Var, obj);
                    return;
                }
                y75Var.run();
                return;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.S(sb.toString());
                final c cVar2 = this.b;
                final xmc xmcVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final w85 w85Var = this.s;
                final db5 db5Var = this.w;
                final TLRPC.User user = this.x;
                final String str5 = this.y;
                final xmc xmcVar3 = this.E;
                final db5 db5Var2 = this.F;
                cVar2.F(false, true, true, new qmc() {
                    @Override
                    public final void a(java.lang.Object r38, java.lang.Object r39) {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.a85.a(java.lang.Object, java.lang.Object):void");
                    }
                });
                return;
        }
    }
}
