package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class xi3 implements ac9 {
    public final byte a;
    public final rl3 b;

    public xi3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
    }

    @Override
    public final void c(int i, View view) {
        kk4 kk4Var;
        byte b = this.a;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                Object obj = rl3Var.D0.y0.G(i).H;
                if (obj instanceof t87) {
                    t87 t87Var = (t87) obj;
                    Bundle bundle = new Bundle();
                    int i2 = (t87.B0(t87Var.k) > 0L ? 1 : (t87.B0(t87Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = t87Var.k;
                    if (i2 >= 0) {
                        bundle.putLong("user_id", t87.B0(message));
                    } else {
                        bundle.putLong("chat_id", -t87.B0(message));
                    }
                    bundle.putInt("message_id", t87Var.e1());
                    bw1 bw1Var = new bw1(bundle);
                    rl3.C3(bw1Var, t87Var);
                    rl3Var.presentFragment(bw1Var);
                    return;
                } else if (obj instanceof lbb) {
                    lbb lbbVar = (lbb) obj;
                    Bundle j = ny6.j(3, "type");
                    j.putString("hashtag", lbbVar.C);
                    j.putInt("storiesCount", lbbVar.J);
                    rl3Var.presentFragment(new dq6(j, null));
                    return;
                } else {
                    return;
                }
            default:
                rl3Var.c0.M0(true);
                ArrayList arrayList = rl3Var.c0.f3;
                if (arrayList.isEmpty()) {
                    kk4Var = mk4.k3[i];
                } else {
                    kk4Var = (kk4) arrayList.get(i);
                }
                rl3Var.B2(kk4Var);
                return;
        }
    }
}
