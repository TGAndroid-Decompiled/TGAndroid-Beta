package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
public final class yzc implements iic {
    public final byte a;
    public final j0d b;

    public yzc(j0d j0dVar, byte b) {
        this.a = b;
        this.b = j0dVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 8;
        j0d j0dVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                j0dVar.q0((TL_wallet.walletUserAddress) obj);
                return;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction != null) {
                    j0dVar.f0 = wallettransaction.fee;
                    j0dVar.D0();
                    return;
                }
                return;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                j0dVar.r = false;
                if (TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    j0dVar.finishFragment();
                    return;
                }
                j0dVar.e = walletuseraddress;
                if (walletuseraddress != null) {
                    j0dVar.h = walletuseraddress.address;
                }
                wa waVar = j0dVar.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                }
                j0dVar.C0();
                j0dVar.s0();
                rzc rzcVar = j0dVar.w;
                if (rzcVar != null) {
                    rzcVar.a(j0dVar.h, j0dVar.f);
                    return;
                }
                return;
            case 3:
                j0dVar.h0 = (String) obj;
                j0dVar.i0 = ((Boolean) obj2).booleanValue();
                j0dVar.Q.setText(j0dVar.h0);
                TextView textView = j0dVar.Q;
                if (!TextUtils.isEmpty(j0dVar.h0)) {
                    i = 0;
                }
                textView.setVisibility(i);
                j0dVar.E0();
                return;
            default:
                j0dVar.h0 = (String) obj;
                j0dVar.i0 = ((Boolean) obj2).booleanValue();
                j0dVar.Q.setText(j0dVar.h0);
                TextView textView2 = j0dVar.Q;
                if (!TextUtils.isEmpty(j0dVar.h0)) {
                    i = 0;
                }
                textView2.setVisibility(i);
                j0dVar.E0();
                return;
        }
    }
}
