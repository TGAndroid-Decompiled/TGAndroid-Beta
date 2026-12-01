package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
public final class zyc implements ihc {
    public final byte a;
    public final kzc b;

    public zyc(kzc kzcVar, byte b) {
        this.a = b;
        this.b = kzcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 8;
        kzc kzcVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                kzcVar.p0((TL_wallet.walletUserAddress) obj);
                return;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction != null) {
                    kzcVar.f0 = wallettransaction.fee;
                    kzcVar.C0();
                    return;
                }
                return;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                kzcVar.r = false;
                if (TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    kzcVar.finishFragment();
                    return;
                }
                kzcVar.e = walletuseraddress;
                if (walletuseraddress != null) {
                    kzcVar.h = walletuseraddress.address;
                }
                va vaVar = kzcVar.a;
                if (vaVar != null) {
                    vaVar.g3.O(true);
                }
                kzcVar.B0();
                kzcVar.r0();
                syc sycVar = kzcVar.w;
                if (sycVar != null) {
                    sycVar.a(kzcVar.h, kzcVar.f);
                    return;
                }
                return;
            case 3:
                kzcVar.h0 = (String) obj;
                kzcVar.i0 = ((Boolean) obj2).booleanValue();
                kzcVar.Q.setText(kzcVar.h0);
                TextView textView = kzcVar.Q;
                if (!TextUtils.isEmpty(kzcVar.h0)) {
                    i = 0;
                }
                textView.setVisibility(i);
                kzcVar.D0();
                return;
            default:
                kzcVar.h0 = (String) obj;
                kzcVar.i0 = ((Boolean) obj2).booleanValue();
                kzcVar.Q.setText(kzcVar.h0);
                TextView textView2 = kzcVar.Q;
                if (!TextUtils.isEmpty(kzcVar.h0)) {
                    i = 0;
                }
                textView2.setVisibility(i);
                kzcVar.D0();
                return;
        }
    }
}
