package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class w66 implements Runnable {
    public final byte a = 1;
    public final LaunchActivity b;
    public final TLObject c;
    public final int d;
    public final String e;
    public final TLRPC.TL_error f;
    public final n86 h;

    public w66(LaunchActivity launchActivity, TLObject tLObject, int i, String str, TLRPC.TL_error tL_error, n86 n86Var) {
        this.b = launchActivity;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.f = tL_error;
        this.h = n86Var;
    }

    @Override
    public final void run() {
        j41 b0;
        int i;
        int i2;
        String str;
        byte b = this.a;
        n86 n86Var = this.h;
        TLRPC.TL_error tL_error = this.f;
        String str2 = this.e;
        TLObject tLObject = this.c;
        switch (b) {
            case 0:
                String str3 = LaunchActivity.G1;
                if (tL_error != null) {
                    e T = LaunchActivity.T();
                    if (T != null) {
                        if ("STARGIFT_ALREADY_BURNED".equalsIgnoreCase(tL_error.text)) {
                            b0 = j41.b0(T);
                            i = 2131624021;
                            i2 = 2131743357;
                        } else {
                            b0 = j41.b0(T);
                            i = 2131624012;
                            i2 = 2131743358;
                        }
                        xu2.u(null, i2, b0, i, 36);
                    } else {
                        return;
                    }
                } else if (tLObject instanceof TL_stars.TL_payments_uniqueStarGift) {
                    TL_stars.TL_payments_uniqueStarGift tL_payments_uniqueStarGift = (TL_stars.TL_payments_uniqueStarGift) tLObject;
                    LaunchActivity launchActivity = this.b;
                    pk7.u1(launchActivity.P).m4(tL_payments_uniqueStarGift.users, false);
                    pk7.u1(launchActivity.P).f4(tL_payments_uniqueStarGift.chats, false);
                    e T2 = LaunchActivity.T();
                    TL_stars.StarGift starGift = tL_payments_uniqueStarGift.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        o6b o6bVar = new o6b(launchActivity, this.d, 0L, null, null);
                        o6bVar.m2(str2, (TL_stars.TL_starGiftUnique) starGift, null);
                        if (T2 != null) {
                            if (T2.getLastStoryViewer() != null && T2.getLastStoryViewer().K0) {
                                T2.getLastStoryViewer().t(o6bVar);
                            } else {
                                T2.showDialog(o6bVar);
                            }
                        } else {
                            o6bVar.show();
                        }
                    }
                }
                try {
                    n86Var.run();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            default:
                String str4 = LaunchActivity.G1;
                boolean z = tLObject instanceof TLRPC.User;
                LaunchActivity launchActivity2 = this.b;
                if (z) {
                    TLRPC.User user = (TLRPC.User) tLObject;
                    pk7.u1(this.d).l4(user, false, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", user.id);
                    launchActivity2.u0(new zv1(bundle));
                } else {
                    StringBuilder p = vu8.p("cant import contact token. token=", str2, " err=");
                    if (tL_error == null) {
                        str = null;
                    } else {
                        str = tL_error.text;
                    }
                    p.append(str);
                    zf4.d(p.toString());
                    m0c.x(null, 2131747731, j41.b0((e) o40.h(1, launchActivity2.e0)), null);
                }
                try {
                    n86Var.run();
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
        }
    }

    public w66(LaunchActivity launchActivity, TLRPC.TL_error tL_error, TLObject tLObject, int i, String str, n86 n86Var) {
        this.b = launchActivity;
        this.f = tL_error;
        this.c = tLObject;
        this.d = i;
        this.e = str;
        this.h = n86Var;
    }
}
