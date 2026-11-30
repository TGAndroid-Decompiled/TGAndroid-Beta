package defpackage;

import java.util.List;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;
public final class xn3 implements Runnable {
    public final byte a = 1;
    public final int b;
    public final long c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public xn3(yn3 yn3Var, boolean z, float[] fArr, long j, int i) {
        this.e = yn3Var;
        this.d = z;
        this.f = fArr;
        this.c = j;
        this.b = i;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xn3.run():void");
    }

    public xn3(uh7 uh7Var, long j, List list, boolean z, int i) {
        this.e = uh7Var;
        this.c = j;
        this.f = list;
        this.d = z;
        this.b = i;
    }

    public xn3(uh7 uh7Var, boolean z, String str, long j, int i, String str2) {
        this.e = uh7Var;
        this.d = z;
        this.f = str;
        this.c = j;
        this.b = i;
    }

    public xn3(LaunchActivity launchActivity, TLObject tLObject, int i, long j, boolean z) {
        this.e = launchActivity;
        this.f = tLObject;
        this.b = i;
        this.c = j;
        this.d = z;
    }
}
