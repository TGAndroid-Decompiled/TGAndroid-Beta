package defpackage;

import java.util.ArrayList;
public final class w0a implements e2a {
    public final x0a a;

    public w0a(x0a x0aVar) {
        this.a = x0aVar;
    }

    @Override
    public final void onRejoinRequested() {
        bm.g3(new gx9(this, (byte) 5));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        bm.g3(new ay9(this, arrayList, (byte) 7));
    }
}
