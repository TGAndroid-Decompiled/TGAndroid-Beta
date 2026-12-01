package defpackage;

import java.util.ArrayList;
public final class wu9 implements gw9 {
    public final xu9 a;

    public wu9(xu9 xu9Var) {
        this.a = xu9Var;
    }

    @Override
    public final void onRejoinRequested() {
        gl.d3(new v89(this, (byte) 24));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        gl.d3(new ko9(this, arrayList, (byte) 13));
    }
}
