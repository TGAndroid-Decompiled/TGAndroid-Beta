package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class y75 implements ohc {
    public final byte a = 0;
    public final String b;
    public final int c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public y75(int i, c cVar, fo7 fo7Var, k85 k85Var, String str, byte[] bArr, byte[] bArr2, atb atbVar) {
        this.c = i;
        this.d = cVar;
        this.e = k85Var;
        this.b = str;
        this.f = bArr;
        this.g = bArr2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        int i;
        byte b = this.a;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                c cVar = (c) obj6;
                k85 k85Var = (k85) obj5;
                byte[] bArr = (byte[]) obj4;
                byte[] bArr2 = (byte[]) obj3;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) obj;
                String str = (String) obj2;
                if (!k85Var.e || k85Var.d) {
                    if (sendtransfer == null) {
                        if (str == null) {
                            str = ue6.M0(2131742548, null);
                        }
                        p31.c0(str);
                        k85Var.d = false;
                        if (!k85Var.f) {
                            k85Var.f = true;
                            k85Var.b.a();
                        }
                        if (!k85Var.e) {
                            k85Var.a.dismiss();
                            return;
                        }
                        return;
                    }
                    int i2 = this.c;
                    ConnectionsManager.getInstance(i2).sendRequestTyped(sendtransfer, new hc((byte) 0), new al4(i2, cVar, this.b, bArr, bArr2, sendtransfer, k85Var));
                    return;
                }
                return;
            case 1:
                qw7 qw7Var = (qw7) obj6;
                Context context = (Context) obj5;
                atb atbVar = (atb) obj4;
                p31 p31Var = (p31) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                HashMap hashMap = dx7.c;
                String str2 = this.b;
                int i3 = this.c;
                if (updates != null) {
                    hashMap.put(str2, Long.valueOf(SystemClock.elapsedRealtime() + 60000));
                    dx7.c();
                    fg7.s1(i3).Y3(updates, false);
                    if (qw7Var != null) {
                        qw7Var.run();
                    }
                    h31 Q = dx7.h().Q(2131623990, 36, ue6.M0(2131749555, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                hashMap.remove(str2);
                dx7.c();
                qx7.u(context, i3, atbVar, p31Var, tL_error, null);
                return;
            default:
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj6;
                Context context2 = (Context) obj5;
                atb atbVar2 = (atb) obj4;
                iwa iwaVar = (iwa) obj3;
                p55 p55Var = (p55) obj;
                Boolean bool = (Boolean) obj2;
                p55Var.h = new TL_wallet.walletOnchainGiftActionDelist();
                p55Var.i = tL_starGiftUnique;
                int i4 = this.c;
                uw7 uw7Var = new uw7(context2, i4, tL_starGiftUnique, atbVar2);
                String str3 = this.b;
                String a0 = ue6.a0(null, null, 2131749824, str3);
                if (bool.booleanValue()) {
                    i = 2131749466;
                } else {
                    i = 2131749467;
                }
                uw7Var.b1(ue6.M0(i, null), a0);
                uw7Var.U1.g(ue6.M0(2131749493, null), qx7.j(p55Var.b), null, null);
                uw7Var.Y0(ue6.M0(2131750385, null));
                uw7Var.l2 = 2131749568;
                uw7Var.Z0(p55Var);
                uw7Var.X0(new a76(iwaVar, tL_starGiftUnique, str3, i4, (byte) 16), new z55(tL_starGiftUnique, str3, (byte) 14), new fx7(context2, i4, atbVar2, uw7Var, bool, (byte) 1));
                uw7Var.show();
                return;
        }
    }

    public y75(String str, int i, qw7 qw7Var, Context context, atb atbVar, p31 p31Var) {
        this.b = str;
        this.c = i;
        this.d = qw7Var;
        this.e = context;
        this.f = atbVar;
        this.g = p31Var;
    }

    public y75(TL_stars.TL_starGiftUnique tL_starGiftUnique, Context context, int i, atb atbVar, String str, iwa iwaVar) {
        this.d = tL_starGiftUnique;
        this.e = context;
        this.c = i;
        this.f = atbVar;
        this.b = str;
        this.g = iwaVar;
    }
}
