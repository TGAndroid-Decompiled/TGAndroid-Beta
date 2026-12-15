package defpackage;

import java.util.ArrayList;
public final class xy9 implements f0a {
    public final yy9 a;

    public xy9(yy9 yy9Var) {
        this.a = yy9Var;
    }

    @Override
    public final void onRejoinRequested() {
        bm.f3(new fv9(this, (byte) 5));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        bm.f3(new ty9(this, arrayList, (byte) 1));
    }
}
