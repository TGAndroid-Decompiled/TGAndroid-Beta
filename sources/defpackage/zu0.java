package defpackage;

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zu0 implements cnc {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public zu0(int i, long j, cnc cncVar, TLRPC.WallPaper wallPaper) {
        this.d = cncVar;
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
                dac dacVar = (dac) obj3;
                om3 om3Var = (om3) obj2;
                Boolean bool = (Boolean) obj;
                if (dacVar != null) {
                    dacVar.finishFragment();
                    om3Var.removeSelfFromStack();
                } else {
                    om3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = oj7.s1(i2).X1(Long.valueOf(j));
                        str = wlc.l(X1);
                        user = X1;
                    } else {
                        TLRPC.Chat M0 = oj7.s1(i2).M0(Long.valueOf(-j));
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
                    SpannableStringBuilder V2 = bm.V2(ki6.a0(null, null, i, str));
                    b0.getClass();
                    b0.V(Arrays.asList(user), V2, null, null).k(false);
                    return;
                }
                return;
            case 1:
                cnc cncVar = (cnc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                b6d b6dVar = (b6d) obj;
                if (b6dVar != null) {
                    cncVar.a(b6dVar);
                    return;
                }
                vt5 b2 = vt5.b(wallPaper.document);
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.A1 = false;
                Point point = bm.q;
                int min = Math.min(point.x, point.y);
                int max = Math.max(point.x, point.y);
                imageReceiver.d0(b2, (min / bm.p) + "_" + (max / bm.p) + "_f", null, ".jpg", wallPaper, 1);
                imageReceiver.h1 = new fg(cncVar, this.b, this.c, (byte) 3);
                ut5.z().J(imageReceiver, null);
                return;
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (((Boolean) obj).booleanValue()) {
                    e41 G = g18.h().G(2131623990, 3, ki6.a0(null, null, 2131749539, str2));
                    G.u = true;
                    G.j();
                    return;
                }
                g18.g(j);
                g18.d.remove(g18.a(i2, j));
                g18.c();
                g18.s(2131749499, tL_messageActionStarGiftOnchainOffer.gift);
                return;
        }
    }

    public zu0(dac dacVar, om3 om3Var, long j, int i) {
        this.d = dacVar;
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
