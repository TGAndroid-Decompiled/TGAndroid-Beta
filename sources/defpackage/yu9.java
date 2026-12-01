package defpackage;

import java.util.ArrayList;
public final class yu9 implements cw9 {
    public final av9 a;

    public yu9(av9 av9Var) {
        this.a = av9Var;
    }

    @Override
    public final void onRejoinRequested() {
        gl.d3(new r89(this, (byte) 25));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        gl.d3(new fq9(this, arrayList, (byte) 14));
    }
}
