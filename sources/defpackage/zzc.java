package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
public final class zzc implements jic {
    public final byte a;
    public final k0d b;

    public zzc(k0d k0dVar, byte b) {
        this.a = b;
        this.b = k0dVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 8;
        k0d k0dVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                k0dVar.q0((TL_wallet.walletUserAddress) obj);
                return;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction != null) {
                    k0dVar.f0 = wallettransaction.fee;
                    k0dVar.D0();
                    return;
                }
                return;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                k0dVar.r = false;
                if (TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    k0dVar.finishFragment();
                    return;
                }
                k0dVar.e = walletuseraddress;
                if (walletuseraddress != null) {
                    k0dVar.h = walletuseraddress.address;
                }
                wa waVar = k0dVar.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                }
                k0dVar.C0();
                k0dVar.s0();
                szc szcVar = k0dVar.w;
                if (szcVar != null) {
                    szcVar.a(k0dVar.h, k0dVar.f);
                    return;
                }
                return;
            case 3:
                k0dVar.h0 = (String) obj;
                k0dVar.i0 = ((Boolean) obj2).booleanValue();
                k0dVar.Q.setText(k0dVar.h0);
                TextView textView = k0dVar.Q;
                if (!TextUtils.isEmpty(k0dVar.h0)) {
                    i = 0;
                }
                textView.setVisibility(i);
                k0dVar.E0();
                return;
            default:
                k0dVar.h0 = (String) obj;
                k0dVar.i0 = ((Boolean) obj2).booleanValue();
                k0dVar.Q.setText(k0dVar.h0);
                TextView textView2 = k0dVar.Q;
                if (!TextUtils.isEmpty(k0dVar.h0)) {
                    i = 0;
                }
                textView2.setVisibility(i);
                k0dVar.E0();
                return;
        }
    }
}
