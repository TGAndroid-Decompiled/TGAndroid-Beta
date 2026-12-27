package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class y00 implements jhe {
    public final byte a;
    public final long b;
    public final Object c;

    public y00(kq7 kq7Var, long j, js0 js0Var) {
        this.a = (byte) 4;
        this.c = kq7Var;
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
                i10 i10Var = (i10) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                FrameLayout frameLayout = i10Var.e2;
                i10Var.U1.setLoading(false);
                i10Var.t2 = false;
                if (bool != null) {
                    if (j > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    m51 m51Var = new m51(i10Var.getContext(), i10Var.K0);
                    m51Var.a.setImageResource(2131231123);
                    if (z) {
                        i = 2131750187;
                    } else {
                        i = 2131750186;
                    }
                    String M0 = qo6.M0(i, null);
                    TextView textView = m51Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(an.o());
                    String a0 = qo6.a0(null, null, 2131750222, Integer.valueOf(i10Var.f2.d.gifts_per_round));
                    TextView textView2 = m51Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    i10Var.Y0();
                    q51.f(frameLayout, m51Var, 2750).j();
                    sgb.v(i10Var.a, false).n(null, false, true);
                }
                if (str != null) {
                    i10Var.Y0();
                    new x51(frameLayout, i10Var.K0).Q(2131624012, 36, qo6.a0(null, null, 2131743327, str)).j();
                    return;
                }
                return;
            case 1:
                e eVar = (e) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    if (TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text)) {
                        rt2.d(2, -j, eVar);
                        return;
                    } else {
                        x51.b0(eVar).g0(tL_error, false);
                        return;
                    }
                }
                rt2.d(1, -j, eVar);
                return;
            case 2:
                h55 h55Var = (h55) obj3;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LongSparseArray longSparseArray = h55Var.e;
                if (tL_StarGiftAuctionState != null) {
                    h55Var.getMessagesController().q4(tL_StarGiftAuctionState.users, false);
                    h55Var.getMessagesController().j4(tL_StarGiftAuctionState.chats, false);
                    Boolean bool3 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool3)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        h55Var.j(j2, new z8e(h55Var, j2, tL_StarGiftAuctionState, (byte) 3));
                        return;
                    }
                    h55Var.f(j2, tL_StarGiftAuctionState);
                    return;
                }
                return;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.I1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    an.h3(new zi2(launchActivity, l, this.b, (byte) 28));
                    return;
                }
                return;
            default:
                kq7 kq7Var = (kq7) obj3;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (((TLRPC.Bool) obj) != null) {
                    kq7Var.j3(0, j, true);
                    return;
                }
                return;
        }
    }

    public y00(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
