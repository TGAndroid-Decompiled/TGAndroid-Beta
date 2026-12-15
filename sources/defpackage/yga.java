package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class yga extends fg9 {
    public final cyb c;
    public final List d;
    public final oj7 e;
    public final int f;
    public final TLRPC.Peer h;

    public yga(cyb cybVar, List list, oj7 oj7Var, int i, TLRPC.Peer peer) {
        this.c = cybVar;
        this.d = list;
        this.e = oj7Var;
        this.f = i;
        this.h = peer;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.size();
    }

    @Override
    public final void t(hh9 hh9Var, int i) {
        long j;
        String str;
        cha chaVar = (cha) hh9Var.a;
        TLRPC.TL_sendAsPeer tL_sendAsPeer = (TLRPC.TL_sendAsPeer) this.d.get(i);
        TLRPC.Peer peer = tL_sendAsPeer.peer;
        long j2 = peer.channel_id;
        if (j2 != 0) {
            j = -j2;
        } else {
            j = 0;
        }
        if (j == 0) {
            long j3 = peer.user_id;
            if (j3 != 0) {
                j = j3;
            }
        }
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TLRPC.Peer peer2 = this.h;
        boolean z = true;
        oj7 oj7Var = this.e;
        if (i2 < 0) {
            TLRPC.Chat M0 = oj7Var.M0(Long.valueOf(-j));
            if (M0 != null) {
                if (tL_sendAsPeer.premium_required) {
                    StringBuilder sb = new StringBuilder();
                    String str2 = M0.title;
                    TextView textView = chaVar.b;
                    sb.append((Object) TextUtils.ellipsize(str2, textView.getPaint(), this.f - bm.M(100.0f), TextUtils.TruncateAt.END));
                    sb.append(" d");
                    SpannableString spannableString = new SpannableString(sb.toString());
                    ip2 ip2Var = new ip2(2131232255, 0);
                    ip2Var.n = 1;
                    ip2Var.c(bm.M(14.0f));
                    ip2Var.a(gyb.w6);
                    spannableString.setSpan(ip2Var, spannableString.length() - 1, spannableString.length(), 33);
                    textView.setEllipsize(null);
                    textView.setText(spannableString);
                } else {
                    chaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                    chaVar.b.setText(M0.title);
                }
                TextView textView2 = chaVar.c;
                if (bf2.T(M0) && !M0.megagroup) {
                    str = "Subscribers";
                } else {
                    str = "Members";
                }
                textView2.setText(ki6.G(M0.participants_count, str, new Object[0]));
                chaVar.a.setAvatar(M0);
            }
            pva pvaVar = chaVar.a;
            if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
                z = false;
            }
            pvaVar.a(z, false);
            return;
        }
        TLRPC.User X1 = oj7Var.X1(Long.valueOf(j));
        if (X1 != null) {
            chaVar.b.setText(wlc.r(X1));
            chaVar.c.setText(ki6.M0(2131742903, null));
            chaVar.a.setAvatar(X1);
        }
        pva pvaVar2 = chaVar.a;
        if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
            z = false;
        }
        pvaVar2.a(z, false);
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        return new hh9(new cha(viewGroup.getContext(), this.c));
    }
}
