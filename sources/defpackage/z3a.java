package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class z3a implements Runnable {
    public final byte a;
    public final c4a b;
    public final Integer c;

    public z3a(c4a c4aVar, Integer num, byte b) {
        this.a = b;
        this.b = c4aVar;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c4a c4aVar = this.b;
        switch (b) {
            case 0:
                c4aVar.d(this.c);
                return;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        c4aVar.Q.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    v2a v2aVar = (v2a) c4aVar;
                    g4a g4aVar = v2aVar.T.e;
                    List list = g4a.b2;
                    g4aVar.k();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = v2aVar.R;
                    long j = ((p3a) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    g4aVar.o(view, Long.valueOf(j), ((p3a) v2aVar.R).e.document, v2aVar.S, num);
                    if (v2aVar.S == null) {
                        iu6.d0(g4aVar.W).F1(tL_emojiStatus);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
