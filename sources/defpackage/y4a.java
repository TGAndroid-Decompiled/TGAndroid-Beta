package defpackage;

import android.view.View;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class y4a implements Runnable {
    public final byte a;
    public final b5a b;
    public final Integer c;

    public y4a(b5a b5aVar, Integer num, byte b) {
        this.a = b;
        this.b = b5aVar;
        this.c = num;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b5a b5aVar = this.b;
        switch (b) {
            case 0:
                b5aVar.d(this.c);
                return;
            default:
                Integer num = this.c;
                if (num != null) {
                    try {
                        b5aVar.Q.performHapticFeedback(0, 1);
                    } catch (Exception unused) {
                    }
                    u3a u3aVar = (u3a) b5aVar;
                    f5a f5aVar = u3aVar.T.e;
                    List list = f5a.b2;
                    f5aVar.k();
                    TLRPC.TL_emojiStatus tL_emojiStatus = new TLRPC.TL_emojiStatus();
                    View view = u3aVar.R;
                    long j = ((o4a) view).e.documentId;
                    tL_emojiStatus.document_id = j;
                    f5aVar.o(view, Long.valueOf(j), ((o4a) u3aVar.R).e.document, u3aVar.S, num);
                    if (u3aVar.S == null) {
                        qu6.d0(f5aVar.W).F1(tL_emojiStatus);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
