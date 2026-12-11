package defpackage;

import java.util.ArrayList;
public final class yx9 implements az9 {
    public final ay9 a;

    public yx9(ay9 ay9Var) {
        this.a = ay9Var;
    }

    @Override
    public final void onRejoinRequested() {
        am.f3(new mw9(this, (byte) 3));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        am.f3(new nx9(this, arrayList, (byte) 3));
    }
}
