package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
public final class yxc implements ggc {
    public final byte a;
    public final kyc b;

    public yxc(kyc kycVar, byte b) {
        this.a = b;
        this.b = kycVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 8;
        kyc kycVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                kycVar.p0((TL_wallet.walletUserAddress) obj);
                return;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction != null) {
                    kycVar.f0 = wallettransaction.fee;
                    kycVar.C0();
                    return;
                }
                return;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                kycVar.r = false;
                if (TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    kycVar.finishFragment();
                    return;
                }
                kycVar.e = walletuseraddress;
                if (walletuseraddress != null) {
                    kycVar.h = walletuseraddress.address;
                }
                wa waVar = kycVar.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                }
                kycVar.B0();
                kycVar.r0();
                rxc rxcVar = kycVar.w;
                if (rxcVar != null) {
                    rxcVar.a(kycVar.h, kycVar.f);
                    return;
                }
                return;
            case 3:
                kycVar.h0 = (String) obj;
                kycVar.i0 = ((Boolean) obj2).booleanValue();
                kycVar.Q.setText(kycVar.h0);
                TextView textView = kycVar.Q;
                if (!TextUtils.isEmpty(kycVar.h0)) {
                    i = 0;
                }
                textView.setVisibility(i);
                kycVar.D0();
                return;
            default:
                kycVar.h0 = (String) obj;
                kycVar.i0 = ((Boolean) obj2).booleanValue();
                kycVar.Q.setText(kycVar.h0);
                TextView textView2 = kycVar.Q;
                if (!TextUtils.isEmpty(kycVar.h0)) {
                    i = 0;
                }
                textView2.setVisibility(i);
                kycVar.D0();
                return;
        }
    }
}
