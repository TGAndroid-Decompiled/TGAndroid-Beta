package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public final class yd5 implements Runnable {
    public final kyc H;
    public final eh5 I;
    public final byte a;
    public final c b;
    public final String c;
    public final kyc d;
    public final TL_wallet.nftItem e;
    public final String f;
    public final String h;
    public final byte[] n;
    public final long r;
    public final we5 s;
    public final eh5 w;
    public final TLRPC.User x;
    public final String y;

    public yd5(c cVar, String str, kyc kycVar, TL_wallet.nftItem nftitem, String str2, String str3, byte[] bArr, long j, we5 we5Var, eh5 eh5Var, TLRPC.User user, String str4, kyc kycVar2, eh5 eh5Var2, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = str;
        this.d = kycVar;
        this.e = nftitem;
        this.f = str2;
        this.h = str3;
        this.n = bArr;
        this.r = j;
        this.s = we5Var;
        this.w = eh5Var;
        this.x = user;
        this.y = str4;
        this.H = kycVar2;
        this.I = eh5Var2;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c cVar = this.b;
                String str = this.c;
                kyc kycVar = this.d;
                yd5 yd5Var = new yd5(cVar, str, kycVar, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x, this.y, this.H, this.I, (byte) 1);
                if (cVar.Y() && !cVar.X()) {
                    c.V("send " + str + ": asking passcode");
                    e T = LaunchActivity.T();
                    if (T == 0) {
                        kycVar.a("PASSCODE_FAILED");
                        return;
                    }
                    ?? obj = new Object();
                    obj.a = true;
                    boolean[] zArr = {false};
                    ne5 ne5Var = new ne5(zArr, kycVar);
                    ne5Var.Z = new ln4(zArr, yd5Var, (byte) 29);
                    T.showAsSheet(ne5Var, obj);
                    return;
                }
                yd5Var.run();
                return;
            default:
                StringBuilder sb = new StringBuilder("send ");
                final String str2 = this.c;
                sb.append(str2);
                sb.append(": ready, get secret phrase");
                c.V(sb.toString());
                final c cVar2 = this.b;
                final kyc kycVar2 = this.d;
                final TL_wallet.nftItem nftitem = this.e;
                final String str3 = this.f;
                final String str4 = this.h;
                final byte[] bArr = this.n;
                final long j = this.r;
                final we5 we5Var = this.s;
                final eh5 eh5Var = this.w;
                final TLRPC.User user = this.x;
                final String str5 = this.y;
                final kyc kycVar3 = this.H;
                final eh5 eh5Var2 = this.I;
                cVar2.H(false, true, true, new dyc() {
                    @Override
                    public final void a(java.lang.Object r38, java.lang.Object r39) {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.ae5.a(java.lang.Object, java.lang.Object):void");
                    }
                });
                return;
        }
    }
}
