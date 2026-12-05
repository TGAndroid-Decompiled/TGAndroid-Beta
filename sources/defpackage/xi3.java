package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class xi3 implements hd9 {
    public final byte a;
    public final rl3 b;

    public xi3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
    }

    @Override
    public final void c(int i, View view) {
        vk4 vk4Var;
        byte b = this.a;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                Object obj = rl3Var.D0.y0.G(i).H;
                if (obj instanceof e97) {
                    e97 e97Var = (e97) obj;
                    Bundle bundle = new Bundle();
                    int i2 = (e97.B0(e97Var.k) > 0L ? 1 : (e97.B0(e97Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = e97Var.k;
                    if (i2 >= 0) {
                        bundle.putLong("user_id", e97.B0(message));
                    } else {
                        bundle.putLong("chat_id", -e97.B0(message));
                    }
                    bundle.putInt("message_id", e97Var.f1());
                    bw1 bw1Var = new bw1(bundle);
                    rl3.C3(bw1Var, e97Var);
                    rl3Var.presentFragment(bw1Var);
                    return;
                } else if (obj instanceof adb) {
                    adb adbVar = (adb) obj;
                    Bundle j = wx6.j(3, "type");
                    j.putString("hashtag", adbVar.C);
                    j.putInt("storiesCount", adbVar.J);
                    rl3Var.presentFragment(new pq6(j, null));
                    return;
                } else {
                    return;
                }
            default:
                rl3Var.c0.M0(true);
                ArrayList arrayList = rl3Var.c0.f3;
                if (arrayList.isEmpty()) {
                    vk4Var = xk4.k3[i];
                } else {
                    vk4Var = (vk4) arrayList.get(i);
                }
                rl3Var.B2(vk4Var);
                return;
        }
    }
}
