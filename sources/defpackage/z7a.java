package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class z7a implements Runnable {
    public final byte a;
    public final c8a b;
    public final Integer c;

    public z7a(c8a c8aVar, Integer num, byte b) {
        this.a = b;
        this.b = c8aVar;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c8a c8aVar = this.b;
        switch (b) {
            case 0:
                c8aVar.d(this.c);
                return;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        c8aVar.Q.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    v6a v6aVar = (v6a) c8aVar;
                    g8a g8aVar = v6aVar.T.e;
                    List list = g8a.b2;
                    g8aVar.k();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = v6aVar.R;
                    long j = ((p7a) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    g8aVar.o(view, Long.valueOf(j), ((p7a) v6aVar.R).e.document, v6aVar.S, num);
                    if (v6aVar.S == null) {
                        sw6.d0(g8aVar.W).F1(tL_emojiStatus);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
