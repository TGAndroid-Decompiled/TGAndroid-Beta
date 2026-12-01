package defpackage;

import java.util.ArrayList;
public final class vu9 implements fw9 {
    public final wu9 a;

    public vu9(wu9 wu9Var) {
        this.a = wu9Var;
    }

    @Override
    public final void onRejoinRequested() {
        gl.d3(new ba9(this, (byte) 22));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        gl.d3(new iq9(this, arrayList, (byte) 12));
    }
}
