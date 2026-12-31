package defpackage;

import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.LaunchActivity;
public final class x46 implements te {
    public final byte a;
    public final int b;
    public final HashMap c;
    public final boolean d;
    public final boolean e;

    public x46(int i, HashMap hashMap, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = i;
        this.c = hashMap;
        this.d = z;
        this.e = z2;
    }

    @Override
    public final void q(bf bfVar, int i) {
        switch (this.a) {
            case 0:
                int i2 = this.b;
                HashMap hashMap = this.c;
                boolean z = this.d;
                boolean z2 = this.e;
                String str = LaunchActivity.I1;
                Utilities.e.b(new ev2(uv2.r(i2), hashMap, z, z2, false, (byte) 0));
                return;
            case 1:
                int i3 = this.b;
                HashMap hashMap2 = this.c;
                boolean z3 = this.d;
                boolean z4 = this.e;
                String str2 = LaunchActivity.I1;
                Utilities.e.b(new ev2(uv2.r(i3), hashMap2, z3, z4, true, (byte) 0));
                return;
            default:
                int i4 = this.b;
                HashMap hashMap3 = this.c;
                boolean z5 = this.d;
                boolean z6 = this.e;
                String str3 = LaunchActivity.I1;
                Utilities.e.b(new ev2(uv2.r(i4), hashMap3, z5, z6, true, (byte) 0));
                return;
        }
    }
}
