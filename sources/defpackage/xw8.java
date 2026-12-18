package defpackage;

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class xw8 extends nw8 {
    public final TLRPC.Document b;
    public final Object c;

    public xw8(Object obj, TLRPC.Document document) {
        boolean z;
        String str;
        this.b = document;
        this.c = obj;
        ug7.M2(document);
        ImageReceiver imageReceiver = this.a;
        if (!ug7.y4(document) && !ug7.S4(document)) {
            z = false;
        } else {
            z = true;
        }
        ug7.P2(document, true);
        oyb f = av3.f(document, j6c.Wc, 1.0f, null);
        qy5 b = qy5.b(document);
        long j = document.size;
        if (z) {
            str = "webp";
        } else {
            str = null;
        }
        imageReceiver.b0(b, "38_38", f, j, str, obj, 0);
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.h0(0.0f, 0.0f, i, i2);
        imageReceiver.g(canvas);
    }
}
