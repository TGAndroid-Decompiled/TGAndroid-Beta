package defpackage;

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zu0 implements zmc {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public zu0(int i, long j, zmc zmcVar, TLRPC.WallPaper wallPaper) {
        this.d = zmcVar;
        this.e = wallPaper;
        this.b = i;
        this.c = j;
    }

    @Override
    public final void a(Object obj) {
        String str;
        TLRPC.User user;
        int i;
        byte b = this.a;
        int i2 = this.b;
        long j = this.c;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                bac bacVar = (bac) obj3;
                om3 om3Var = (om3) obj2;
                Boolean bool = (Boolean) obj;
                if (bacVar != null) {
                    bacVar.finishFragment();
                    om3Var.removeSelfFromStack();
                } else {
                    om3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = mj7.s1(i2).X1(Long.valueOf(j));
                        str = tlc.l(X1);
                        user = X1;
                    } else {
                        TLRPC.Chat M0 = mj7.s1(i2).M0(Long.valueOf(-j));
                        if (M0 == null) {
                            str = "";
                            user = M0;
                        } else {
                            str = M0.title;
                            user = M0;
                        }
                    }
                    m41 b0 = m41.b0(S);
                    if (bool.booleanValue()) {
                        i = 2131752963;
                    } else {
                        i = 2131752962;
                    }
                    SpannableStringBuilder V2 = bm.V2(ii6.a0(null, null, i, str));
                    b0.getClass();
                    b0.V(Arrays.asList(user), V2, null, null).k(false);
                    return;
                }
                return;
            case 1:
                zmc zmcVar = (zmc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                z5d z5dVar = (z5d) obj;
                if (z5dVar != null) {
                    zmcVar.a(z5dVar);
                    return;
                }
                tt5 b2 = tt5.b(wallPaper.document);
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.A1 = false;
                Point point = bm.q;
                int min = Math.min(point.x, point.y);
                int max = Math.max(point.x, point.y);
                imageReceiver.d0(b2, (min / bm.p) + "_" + (max / bm.p) + "_f", null, ".jpg", wallPaper, 1);
                imageReceiver.h1 = new fg(zmcVar, this.b, this.c, (byte) 3);
                st5.z().J(imageReceiver, null);
                return;
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (((Boolean) obj).booleanValue()) {
                    e41 G = e18.h().G(2131623990, 3, ii6.a0(null, null, 2131749539, str2));
                    G.u = true;
                    G.j();
                    return;
                }
                e18.g(j);
                e18.d.remove(e18.a(i2, j));
                e18.c();
                e18.s(2131749499, tL_messageActionStarGiftOnchainOffer.gift);
                return;
        }
    }

    public zu0(bac bacVar, om3 om3Var, long j, int i) {
        this.d = bacVar;
        this.e = om3Var;
        this.c = j;
        this.b = i;
    }

    public zu0(String str, long j, int i, TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer) {
        this.d = str;
        this.c = j;
        this.b = i;
        this.e = tL_messageActionStarGiftOnchainOffer;
    }
}
