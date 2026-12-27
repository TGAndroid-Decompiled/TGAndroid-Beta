package defpackage;

import java.util.ArrayList;
public final class w7a implements e9a {
    public final x7a a;

    public w7a(x7a x7aVar) {
        this.a = x7aVar;
    }

    @Override
    public final void onRejoinRequested() {
        an.h3(new ay9(this, (byte) 12));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        an.h3(new wy9(this, arrayList, (byte) 17));
    }
}
