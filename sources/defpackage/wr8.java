package defpackage;

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class wr8 extends mr8 {
    public final TLRPC.Document b;
    public final Object c;

    public wr8(Object obj, TLRPC.Document document) {
        boolean z;
        String str;
        this.b = document;
        this.c = obj;
        fc7.N2(document);
        ImageReceiver imageReceiver = this.a;
        if (!fc7.D4(document) && !fc7.X4(document)) {
            z = false;
        } else {
            z = true;
        }
        fc7.Q2(document, true);
        tsb f = os3.f(document, p0c.Wc, 1.0f, null);
        gu5 b = gu5.b(document);
        long j = document.size;
        if (z) {
            str = "webp";
        } else {
            str = null;
        }
        imageReceiver.a0(b, "38_38", f, j, str, obj, 0);
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0(0.0f, 0.0f, i, i2);
        imageReceiver.g(canvas);
    }
}
