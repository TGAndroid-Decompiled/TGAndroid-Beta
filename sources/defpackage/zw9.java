package defpackage;

import java.util.ArrayList;
public final class zw9 implements dy9 {
    public final cx9 a;

    public zw9(cx9 cx9Var) {
        this.a = cx9Var;
    }

    @Override
    public final void onRejoinRequested() {
        pl.e3(new l79(this, (byte) 29));
    }

    @Override
    public final void onStreamChannels(ArrayList arrayList) {
        pl.e3(new hi9(this, arrayList, (byte) 25));
    }
}
