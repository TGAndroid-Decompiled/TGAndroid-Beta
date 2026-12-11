package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class x8a implements Runnable {
    public final byte a;
    public final a9a b;
    public final Integer c;

    public x8a(a9a a9aVar, Integer num, byte b) {
        this.a = b;
        this.b = a9aVar;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a9a a9aVar = this.b;
        switch (b) {
            case 0:
                a9aVar.d(this.c);
                return;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        a9aVar.Q.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    t7a t7aVar = (t7a) a9aVar;
                    e9a e9aVar = t7aVar.T.e;
                    List list = e9a.b2;
                    e9aVar.k();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = t7aVar.R;
                    long j = ((n8a) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    e9aVar.o(view, Long.valueOf(j), ((n8a) t7aVar.R).e.document, t7aVar.S, num);
                    if (t7aVar.S == null) {
                        rx6.d0(e9aVar.W).F1(tL_emojiStatus);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
