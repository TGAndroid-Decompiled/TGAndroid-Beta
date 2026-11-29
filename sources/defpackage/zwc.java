package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
public final class zwc implements kfc {
    public final byte a;
    public final jxc b;

    public zwc(jxc jxcVar, byte b) {
        this.a = b;
        this.b = jxcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 8;
        jxc jxcVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                jxcVar.q0((TL_wallet.walletUserAddress) obj);
                return;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction != null) {
                    jxcVar.f0 = wallettransaction.fee;
                    jxcVar.D0();
                    return;
                }
                return;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                jxcVar.r = false;
                if (TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    jxcVar.finishFragment();
                    return;
                }
                jxcVar.e = walletuseraddress;
                if (walletuseraddress != null) {
                    jxcVar.h = walletuseraddress.address;
                }
                wa waVar = jxcVar.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                }
                jxcVar.C0();
                jxcVar.s0();
                qwc qwcVar = jxcVar.w;
                if (qwcVar != null) {
                    qwcVar.a(jxcVar.h, jxcVar.f);
                    return;
                }
                return;
            case 3:
                jxcVar.h0 = (String) obj;
                jxcVar.i0 = ((Boolean) obj2).booleanValue();
                jxcVar.Q.setText(jxcVar.h0);
                TextView textView = jxcVar.Q;
                if (!TextUtils.isEmpty(jxcVar.h0)) {
                    i = 0;
                }
                textView.setVisibility(i);
                jxcVar.E0();
                return;
            default:
                jxcVar.h0 = (String) obj;
                jxcVar.i0 = ((Boolean) obj2).booleanValue();
                jxcVar.Q.setText(jxcVar.h0);
                TextView textView2 = jxcVar.Q;
                if (!TextUtils.isEmpty(jxcVar.h0)) {
                    i = 0;
                }
                textView2.setVisibility(i);
                jxcVar.E0();
                return;
        }
    }
}
