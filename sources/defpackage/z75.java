package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class z75 implements Runnable {
    public final zmc E;
    public final eb5 F;
    public final byte a;
    public final c b;
    public final String c;
    public final zmc d;
    public final TL_wallet.nftItem e;
    public final String f;
    public final String h;
    public final byte[] n;
    public final long r;
    public final x85 s;
    public final eb5 w;
    public final TLRPC.User x;
    public final String y;

    public z75(c cVar, String str, zmc zmcVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, x85 x85Var, eb5 eb5Var, TLRPC.User user, String str4, zmc zmcVar2, eb5 eb5Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = zmcVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = x85Var;
        this.w = eb5Var;
        this.x = user;
        this.y = str4;
        this.E = zmcVar2;
        this.F = eb5Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                zmc zmcVar = this.d;
                z75 z75Var = new z75(cVar, str, zmcVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.E, this.F, (byte) 1);
                if (cVar.V() && !cVar.U()) {
                    c.S("send " + str + ": asking passcode");
                    e S = LaunchActivity.S();
                    if (S == 0) {
                        zmcVar.a("PASSCODE_FAILED");
                        return;
                    }
                    ?? obj = new Object();
                    obj.a = true;
                    boolean[] zArr = {false};
                    o85 o85Var = new o85(zArr, zmcVar);
                    o85Var.W = new si4(zArr, z75Var, (byte) 20);
                    S.showAsSheet(o85Var, obj);
                    return;
                }
                z75Var.run();
                return;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.S(sb.toString());
                final c cVar2 = this.b;
                final zmc zmcVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final x85 x85Var = this.s;
                final eb5 eb5Var = this.w;
                final TLRPC.User user = this.x;
                final String str5 = this.y;
                final zmc zmcVar3 = this.E;
                final eb5 eb5Var2 = this.F;
                cVar2.F(false, true, true, new smc() {
                    @Override
                    public final void a(java.lang.Object r38, java.lang.Object r39) {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.b85.a(java.lang.Object, java.lang.Object):void");
                    }
                });
                return;
        }
    }
}
