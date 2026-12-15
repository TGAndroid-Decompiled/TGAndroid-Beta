package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class w75 implements Runnable {
    public final qmc E;
    public final bb5 F;
    public final byte a;
    public final c b;
    public final String c;
    public final qmc d;
    public final TL_wallet.nftItem e;
    public final String f;
    public final String h;
    public final byte[] n;
    public final long r;
    public final u85 s;
    public final bb5 w;
    public final TLRPC.User x;
    public final String y;

    public w75(c cVar, String str, qmc qmcVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, u85 u85Var, bb5 bb5Var, TLRPC.User user, String str4, qmc qmcVar2, bb5 bb5Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = qmcVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = u85Var;
        this.w = bb5Var;
        this.x = user;
        this.y = str4;
        this.E = qmcVar2;
        this.F = bb5Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                qmc qmcVar = this.d;
                w75 w75Var = new w75(cVar, str, qmcVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.E, this.F, (byte) 1);
                if (cVar.V() && !cVar.U()) {
                    c.S("send " + str + ": asking passcode");
                    e S = LaunchActivity.S();
                    if (S == 0) {
                        qmcVar.a("PASSCODE_FAILED");
                        return;
                    }
                    ?? obj = new Object();
                    obj.a = true;
                    boolean[] zArr = {false};
                    l85 l85Var = new l85(zArr, qmcVar);
                    l85Var.W = new pi4(zArr, w75Var, (byte) 20);
                    S.showAsSheet(l85Var, obj);
                    return;
                }
                w75Var.run();
                return;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.S(sb.toString());
                final c cVar2 = this.b;
                final qmc qmcVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final u85 u85Var = this.s;
                final bb5 bb5Var = this.w;
                final TLRPC.User user = this.x;
                final String str5 = this.y;
                final qmc qmcVar3 = this.E;
                final bb5 bb5Var2 = this.F;
                cVar2.F(false, true, true, new jmc() {
                    @Override
                    public final void a(java.lang.Object r38, java.lang.Object r39) {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.y75.a(java.lang.Object, java.lang.Object):void");
                    }
                });
                return;
        }
    }
}
