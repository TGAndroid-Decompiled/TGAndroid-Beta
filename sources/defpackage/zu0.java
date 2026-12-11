package defpackage;

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zu0 implements xkc {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public zu0(int i, long j, xkc xkcVar, TLRPC.WallPaper wallPaper) {
        this.d = xkcVar;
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
                z7c z7cVar = (z7c) obj3;
                am3 am3Var = (am3) obj2;
                Boolean bool = (Boolean) obj;
                if (z7cVar != null) {
                    z7cVar.finishFragment();
                    am3Var.removeSelfFromStack();
                } else {
                    am3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(j));
                        str = rjc.l(X1);
                        user = X1;
                    } else {
                        TLRPC.Chat M0 = li7.s1(i2).M0(Long.valueOf(-j));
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
                    SpannableStringBuilder V2 = am.V2(jh6.a0(null, null, i, str));
                    b0.getClass();
                    b0.V(Arrays.asList(user), V2, null, null).k(false);
                    return;
                }
                return;
            case 1:
                xkc xkcVar = (xkc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                u3d u3dVar = (u3d) obj;
                if (u3dVar != null) {
                    xkcVar.a(u3dVar);
                    return;
                }
                vs5 b2 = vs5.b(wallPaper.document);
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.A1 = false;
                Point point = am.q;
                int min = Math.min(point.x, point.y);
                int max = Math.max(point.x, point.y);
                imageReceiver.d0(b2, (min / am.p) + "_" + (max / am.p) + "_f", null, ".jpg", wallPaper, 1);
                imageReceiver.h1 = new eg(xkcVar, this.b, this.c, (byte) 3);
                us5.z().J(imageReceiver, null);
                return;
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (((Boolean) obj).booleanValue()) {
                    e41 G = b08.h().G(2131623990, 3, jh6.a0(null, null, 2131749548, str2));
                    G.u = true;
                    G.j();
                    return;
                }
                b08.g(j);
                b08.d.remove(b08.a(i2, j));
                b08.c();
                b08.s(2131749508, tL_messageActionStarGiftOnchainOffer.gift);
                return;
        }
    }

    public zu0(z7c z7cVar, am3 am3Var, long j, int i) {
        this.d = z7cVar;
        this.e = am3Var;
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
