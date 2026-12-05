package defpackage;

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class wn8 extends mn8 {
    public final TLRPC.Document b;
    public final Object c;

    public wn8(Object obj, TLRPC.Document document) {
        boolean z;
        String str;
        this.b = document;
        this.c = obj;
        e97.I2(document);
        ImageReceiver imageReceiver = this.a;
        if (!e97.u4(document) && !e97.N4(document)) {
            z = false;
        } else {
            z = true;
        }
        e97.L2(document, true);
        pnb f = nr3.f(document, lvb.cd, 1.0f, null);
        lr5 b = lr5.b(document);
        long j = document.size;
        if (z) {
            str = "webp";
        } else {
            str = null;
        }
        imageReceiver.c0(b, "38_38", f, j, str, obj, 0);
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        ImageReceiver imageReceiver = this.a;
        imageReceiver.i0(0.0f, 0.0f, i, i2);
        imageReceiver.h(canvas, null);
    }
}
