package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class y66 implements Runnable {
    public final byte a = 1;
    public final LaunchActivity b;
    public final TLObject c;
    public final int d;
    public final String e;
    public final TLRPC.TL_error f;
    public final j66 h;

    public y66(LaunchActivity launchActivity, TLObject tLObject, int i, String str, TLRPC.TL_error tL_error, j66 j66Var) {
        this.b = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.f = tL_error;
        this.h = j66Var;
    }

    @Override
    public final void run() {
        u41 b0;
        int i;
        int i2;
        String str;
        byte b = this.a;
        j66 j66Var = this.h;
        TLRPC.TL_error tL_error = this.f;
        String str2 = this.e;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                String str3 = LaunchActivity.I1;
                if (tL_error != null) {
                    e T = LaunchActivity.T();
                    if (T != null) {
                        if ("STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                            b0 = u41.b0(T);
                            i = 2131624021;
                            i2 = 2131743329;
                        } else {
                            b0 = u41.b0(T);
                            i = 2131624012;
                            i2 = 2131743330;
                        }
                        du2.v(null, i2, b0, i, 36);
                    } else {
                        return;
                    }
                } else if (tLObject instanceof jgd) {
                    jgd jgdVar = (jgd) tLObject;
                    LaunchActivity launchActivity = this.b;
                    gj7.w1(launchActivity.S).q4(jgdVar.users, false);
                    gj7.w1(launchActivity.S).j4(jgdVar.chats, false);
                    e T2 = LaunchActivity.T();
                    TL_stars.StarGift starGift = jgdVar.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        c3b c3bVar = new c3b(launchActivity, this.d, 0L, null, null);
                        c3bVar.n2(str2, (TL_stars.TL_starGiftUnique) starGift, null);
                        if (T2 != null) {
                            if (T2.getLastStoryViewer() != null && T2.getLastStoryViewer().N0) {
                                T2.getLastStoryViewer().t(c3bVar);
                            } else {
                                T2.showDialog(c3bVar);
                            }
                        } else {
                            c3bVar.show();
                        }
                    }
                }
                try {
                    j66Var.run();
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            default:
                String str4 = LaunchActivity.I1;
                boolean z = tLObject instanceof qzc;
                LaunchActivity launchActivity2 = this.b;
                if (z) {
                    qzc qzcVar = (qzc) tLObject;
                    gj7.w1(this.d).p4(qzcVar, false, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", qzcVar.id);
                    launchActivity2.u0(new yv1(bundle));
                } else {
                    StringBuilder p = vs8.p("cant import contact token. token=", str2, " err=");
                    if (tL_error == null) {
                        str = null;
                    } else {
                        str = tL_error.text;
                    }
                    p.append(str);
                    tg4.d(p.toString());
                    emb.w(null, 2131747703, u41.b0((e) h50.g(1, launchActivity2.h0)), null);
                }
                try {
                    j66Var.run();
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
        }
    }

    public y66(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, String str, j66 j66Var) {
        this.b = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.h = j66Var;
    }
}
