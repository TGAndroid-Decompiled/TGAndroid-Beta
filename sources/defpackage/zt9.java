package defpackage;

import java.util.ArrayList;
public final class zt9 implements dv9 {
    public final bu9 a;

    public zt9(bu9 bu9Var) {
        this.a = bu9Var;
    }

    @Override
    public final void onRejoinRequested() {
        hl.d3(new j99(this, (byte) 21));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        hl.d3(new fp9(this, arrayList, (byte) 14));
    }
}
