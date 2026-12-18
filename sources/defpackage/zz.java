package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zz implements rvc {
    public final byte a;
    public final long b;
    public final Object c;

    public zz(ep7 ep7Var, long j, or0 or0Var) {
        this.a = (byte) 4;
        this.c = ep7Var;
        this.b = j;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        int i;
        byte b = this.a;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                k00 k00Var = (k00) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                FrameLayout frameLayout = k00Var.e2;
                k00Var.U1.setLoading(false);
                k00Var.t2 = false;
                if (bool != null) {
                    if (j > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    s41 s41Var = new s41(k00Var.getContext(), k00Var.K0);
                    s41Var.a.setImageResource(2131231122);
                    if (z) {
                        i = 2131750234;
                    } else {
                        i = 2131750233;
                    }
                    String M0 = on6.M0(i, null);
                    TextView textView = s41Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(cm.o());
                    String a0 = on6.a0(null, null, 2131750269, Integer.valueOf(k00Var.f2.d.gifts_per_round));
                    TextView textView2 = s41Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    k00Var.X0();
                    w41.f(frameLayout, s41Var, 2750).j();
                    afb.v(k00Var.a, false).n(null, false, true);
                }
                if (str != null) {
                    k00Var.X0();
                    new d51(frameLayout, k00Var.K0).Q(2131624012, 36, on6.a0(null, null, 2131743400, str)).j();
                    return;
                }
                return;
            case 1:
                e eVar = (e) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    if (TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text)) {
                        ws2.d(2, -j, eVar);
                        return;
                    } else {
                        d51.b0(eVar).g0(tL_error, false);
                        return;
                    }
                }
                ws2.d(1, -j, eVar);
                return;
            case 2:
                i45 i45Var = (i45) obj3;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LongSparseArray longSparseArray = i45Var.e;
                if (tL_StarGiftAuctionState != null) {
                    i45Var.getMessagesController().k4(tL_StarGiftAuctionState.users, false);
                    i45Var.getMessagesController().d4(tL_StarGiftAuctionState.chats, false);
                    Boolean bool3 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool3)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        i45Var.j(j2, new pnc(i45Var, j2, tL_StarGiftAuctionState, (byte) 3));
                        return;
                    }
                    i45Var.f(j2, tL_StarGiftAuctionState);
                    return;
                }
                return;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.G1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    cm.f3(new ei2(launchActivity, l, this.b, (byte) 28));
                    return;
                }
                return;
            default:
                ep7 ep7Var = (ep7) obj3;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (((TLRPC.Bool) obj) != null) {
                    ep7Var.e3(0, j, true);
                    return;
                }
                return;
        }
    }

    public zz(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
