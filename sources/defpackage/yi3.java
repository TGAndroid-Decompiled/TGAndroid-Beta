package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class yi3 implements ac9 {
    public final byte a;
    public final sl3 b;

    public yi3(sl3 sl3Var, byte b) {
        this.a = b;
        this.b = sl3Var;
    }

    @Override
    public final void c(int i, View view) {
        kk4 kk4Var;
        byte b = this.a;
        sl3 sl3Var = this.b;
        switch (b) {
            case 0:
                Object obj = sl3Var.D0.y0.G(i).H;
                if (obj instanceof u87) {
                    u87 u87Var = (u87) obj;
                    Bundle bundle = new Bundle();
                    int i2 = (u87.B0(u87Var.k) > 0L ? 1 : (u87.B0(u87Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = u87Var.k;
                    if (i2 >= 0) {
                        bundle.putLong("user_id", u87.B0(message));
                    } else {
                        bundle.putLong("chat_id", -u87.B0(message));
                    }
                    bundle.putInt("message_id", u87Var.f1());
                    cw1 cw1Var = new cw1(bundle);
                    sl3.C3(cw1Var, u87Var);
                    sl3Var.presentFragment(cw1Var);
                    return;
                } else if (obj instanceof lbb) {
                    lbb lbbVar = (lbb) obj;
                    Bundle j = x07.j(3, "type");
                    j.putString("hashtag", lbbVar.C);
                    j.putInt("storiesCount", lbbVar.J);
                    sl3Var.presentFragment(new eq6(j, null));
                    return;
                } else {
                    return;
                }
            default:
                sl3Var.c0.M0(true);
                ArrayList arrayList = sl3Var.c0.f3;
                if (arrayList.isEmpty()) {
                    kk4Var = mk4.k3[i];
                } else {
                    kk4Var = (kk4) arrayList.get(i);
                }
                sl3Var.B2(kk4Var);
                return;
        }
    }
}
