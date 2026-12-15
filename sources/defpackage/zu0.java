package defpackage;

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zu0 implements qmc {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public zu0(int i, long j, qmc qmcVar, TLRPC.WallPaper wallPaper) {
        this.d = qmcVar;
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
                s9c s9cVar = (s9c) obj3;
                nm3 nm3Var = (nm3) obj2;
                Boolean bool = (Boolean) obj;
                if (s9cVar != null) {
                    s9cVar.finishFragment();
                    nm3Var.removeSelfFromStack();
                } else {
                    nm3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = ij7.s1(i2).X1(Long.valueOf(j));
                        str = klc.l(X1);
                        user = X1;
                    } else {
                        TLRPC.Chat M0 = ij7.s1(i2).M0(Long.valueOf(-j));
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
                    SpannableStringBuilder V2 = bm.V2(fi6.a0(null, null, i, str));
                    b0.getClass();
                    b0.V(Arrays.asList(user), V2, null, null).k(false);
                    return;
                }
                return;
            case 1:
                qmc qmcVar = (qmc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                n5d n5dVar = (n5d) obj;
                if (n5dVar != null) {
                    qmcVar.a(n5dVar);
                    return;
                }
                qt5 b2 = qt5.b(wallPaper.document);
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.A1 = false;
                Point point = bm.q;
                int min = Math.min(point.x, point.y);
                int max = Math.max(point.x, point.y);
                imageReceiver.d0(b2, (min / bm.p) + "_" + (max / bm.p) + "_f", null, ".jpg", wallPaper, 1);
                imageReceiver.h1 = new fg(qmcVar, this.b, this.c, (byte) 3);
                pt5.z().J(imageReceiver, null);
                return;
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (((Boolean) obj).booleanValue()) {
                    e41 G = a18.h().G(2131623990, 3, fi6.a0(null, null, 2131749539, str2));
                    G.u = true;
                    G.j();
                    return;
                }
                a18.g(j);
                a18.d.remove(a18.a(i2, j));
                a18.c();
                a18.s(2131749499, tL_messageActionStarGiftOnchainOffer.gift);
                return;
        }
    }

    public zu0(s9c s9cVar, nm3 nm3Var, long j, int i) {
        this.d = s9cVar;
        this.e = nm3Var;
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
