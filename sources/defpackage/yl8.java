package defpackage;

import android.graphics.Canvas;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class yl8 extends ol8 {
    public final TLRPC.Document b;
    public final Object c;

    public yl8(Object obj, TLRPC.Document document) {
        boolean z;
        String str;
        this.b = document;
        this.c = obj;
        a87.H2(document);
        ImageReceiver imageReceiver = this.a;
        if (!a87.t4(document) && !a87.M4(document)) {
            z = false;
        } else {
            z = true;
        }
        a87.K2(document, true);
        ilb f = sq3.f(document, ctb.cd, 1.0f, null);
        jq5 b = jq5.b(document);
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
