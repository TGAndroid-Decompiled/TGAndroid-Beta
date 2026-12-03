package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class xi3 implements zb9 {
    public final byte a;
    public final rl3 b;

    public xi3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
    }

    @Override
    public final void c(int i, View view) {
        jk4 jk4Var;
        byte b = this.a;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                Object obj = rl3Var.D0.y0.G(i).H;
                if (obj instanceof s87) {
                    s87 s87Var = (s87) obj;
                    Bundle bundle = new Bundle();
                    int i2 = (s87.B0(s87Var.k) > 0L ? 1 : (s87.B0(s87Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = s87Var.k;
                    if (i2 >= 0) {
                        bundle.putLong("user_id", s87.B0(message));
                    } else {
                        bundle.putLong("chat_id", -s87.B0(message));
                    }
                    bundle.putInt("message_id", s87Var.e1());
                    bw1 bw1Var = new bw1(bundle);
                    rl3.C3(bw1Var, s87Var);
                    rl3Var.presentFragment(bw1Var);
                    return;
                } else if (obj instanceof kbb) {
                    kbb kbbVar = (kbb) obj;
                    Bundle j = my6.j(3, "type");
                    j.putString("hashtag", kbbVar.C);
                    j.putInt("storiesCount", kbbVar.J);
                    rl3Var.presentFragment(new cq6(j, null));
                    return;
                } else {
                    return;
                }
            default:
                rl3Var.c0.M0(true);
                ArrayList arrayList = rl3Var.c0.f3;
                if (arrayList.isEmpty()) {
                    jk4Var = lk4.k3[i];
                } else {
                    jk4Var = (jk4) arrayList.get(i);
                }
                rl3Var.B2(jk4Var);
                return;
        }
    }
}
