package defpackage;

import android.graphics.Point;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zu0 implements glc {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final Object d;
    public final Object e;

    public zu0(int i, long j, glc glcVar, TLRPC.WallPaper wallPaper) {
        this.d = glcVar;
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
                f8c f8cVar = (f8c) obj3;
                bm3 bm3Var = (bm3) obj2;
                Boolean bool = (Boolean) obj;
                if (f8cVar != null) {
                    f8cVar.finishFragment();
                    bm3Var.removeSelfFromStack();
                } else {
                    bm3Var.finishFragment();
                }
                e S = LaunchActivity.S();
                if (S != null) {
                    if (j >= 0) {
                        TLRPC.User X1 = xi7.s1(i2).X1(Long.valueOf(j));
                        str = bkc.l(X1);
                        user = X1;
                    } else {
                        TLRPC.Chat M0 = xi7.s1(i2).M0(Long.valueOf(-j));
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
                        i = 2131752962;
                    } else {
                        i = 2131752961;
                    }
                    SpannableStringBuilder V2 = bm.V2(kh6.a0(null, null, i, str));
                    b0.getClass();
                    b0.V(Arrays.asList(user), V2, null, null).k(false);
                    return;
                }
                return;
            case 1:
                glc glcVar = (glc) obj3;
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj2;
                e4d e4dVar = (e4d) obj;
                if (e4dVar != null) {
                    glcVar.a(e4dVar);
                    return;
                }
                ws5 b2 = ws5.b(wallPaper.document);
                ImageReceiver imageReceiver = new ImageReceiver(null);
                imageReceiver.A1 = false;
                Point point = bm.q;
                int min = Math.min(point.x, point.y);
                int max = Math.max(point.x, point.y);
                imageReceiver.d0(b2, (min / bm.p) + "_" + (max / bm.p) + "_f", null, ".jpg", wallPaper, 1);
                imageReceiver.h1 = new fg(glcVar, this.b, this.c, (byte) 3);
                vs5.z().J(imageReceiver, null);
                return;
            default:
                String str2 = (String) obj3;
                TLRPC.TL_messageActionStarGiftOnchainOffer tL_messageActionStarGiftOnchainOffer = (TLRPC.TL_messageActionStarGiftOnchainOffer) obj2;
                if (((Boolean) obj).booleanValue()) {
                    e41 G = o08.h().G(2131623990, 3, kh6.a0(null, null, 2131749556, str2));
                    G.u = true;
                    G.j();
                    return;
                }
                o08.g(j);
                o08.d.remove(o08.a(i2, j));
                o08.c();
                o08.s(2131749516, tL_messageActionStarGiftOnchainOffer.gift);
                return;
        }
    }

    public zu0(f8c f8cVar, bm3 bm3Var, long j, int i) {
        this.d = f8cVar;
        this.e = bm3Var;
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
