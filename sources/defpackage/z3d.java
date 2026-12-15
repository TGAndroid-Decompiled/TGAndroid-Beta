package defpackage;

import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_wallet;
public final class z3d implements jmc {
    public final byte a;
    public final j4d b;

    public z3d(j4d j4dVar, byte b) {
        this.a = b;
        this.b = j4dVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        int i = 8;
        j4d j4dVar = this.b;
        switch (b) {
            case 0:
                String str = (String) obj2;
                j4dVar.r0((TL_wallet.walletUserAddress) obj);
                return;
            case 1:
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (wallettransaction != null) {
                    j4dVar.f0 = wallettransaction.fee;
                    j4dVar.E0();
                    return;
                }
                return;
            case 2:
                TL_wallet.walletUserAddress walletuseraddress = (TL_wallet.walletUserAddress) obj;
                j4dVar.r = false;
                if (TextUtils.equals((String) obj2, "WALLET_USER_UNAVAILABLE")) {
                    j4dVar.finishFragment();
                    return;
                }
                j4dVar.e = walletuseraddress;
                if (walletuseraddress != null) {
                    j4dVar.h = walletuseraddress.address;
                }
                za zaVar = j4dVar.a;
                if (zaVar != null) {
                    zaVar.h3.O(true);
                }
                j4dVar.D0();
                j4dVar.t0();
                r3d r3dVar = j4dVar.w;
                if (r3dVar != null) {
                    r3dVar.a(j4dVar.h, j4dVar.f);
                    return;
                }
                return;
            case 3:
                j4dVar.h0 = (String) obj;
                j4dVar.i0 = ((Boolean) obj2).booleanValue();
                j4dVar.Q.setText(j4dVar.h0);
                TextView textView = j4dVar.Q;
                if (!TextUtils.isEmpty(j4dVar.h0)) {
                    i = 0;
                }
                textView.setVisibility(i);
                j4dVar.F0();
                return;
            default:
                j4dVar.h0 = (String) obj;
                j4dVar.i0 = ((Boolean) obj2).booleanValue();
                j4dVar.Q.setText(j4dVar.h0);
                TextView textView2 = j4dVar.Q;
                if (!TextUtils.isEmpty(j4dVar.h0)) {
                    i = 0;
                }
                textView2.setVisibility(i);
                j4dVar.F0();
                return;
        }
    }
}
