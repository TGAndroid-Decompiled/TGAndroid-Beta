package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class x5a implements Runnable {
    public final byte a;
    public final a6a b;
    public final Integer c;

    public x5a(a6a a6aVar, Integer num, byte b) {
        this.a = b;
        this.b = a6aVar;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a6a a6aVar = this.b;
        switch (b) {
            case 0:
                a6aVar.d(this.c);
                return;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        a6aVar.Q.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    t4a t4aVar = (t4a) a6aVar;
                    e6a e6aVar = t4aVar.T.e;
                    List list = e6a.b2;
                    e6aVar.k();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = t4aVar.R;
                    long j = ((n5a) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    e6aVar.o(view, Long.valueOf(j), ((n5a) t4aVar.R).e.document, t4aVar.S, num);
                    if (t4aVar.S == null) {
                        nv6.d0(e6aVar.W).F1(tL_emojiStatus);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
