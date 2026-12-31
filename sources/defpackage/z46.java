package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;
public final class z46 implements RequestDelegate {
    public final byte a = 1;
    public final boolean b;
    public final int c;
    public final long d;
    public final Object e;

    public z46(int i, long j, yjf yjfVar, boolean z) {
        this.b = z;
        this.c = i;
        this.d = j;
        this.e = yjfVar;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                pm.h3(new fp3((LaunchActivity) obj, tLObject, this.c, this.d, this.b));
                return;
            default:
                pm.h3(new fp3(jxbVar, this.b, this.c, this.d, (yjf) obj));
                return;
        }
    }

    public z46(LaunchActivity launchActivity, int i, long j, boolean z) {
        this.e = launchActivity;
        this.c = i;
        this.d = j;
        this.b = z;
    }
}
