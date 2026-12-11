package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class wn7 implements View.OnClickListener {
    public final byte a;
    public final co7 b;

    public wn7(co7 co7Var, byte b) {
        this.a = b;
        this.b = co7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        co7 co7Var = this.b;
        switch (b) {
            case 0:
                bo7 bo7Var = co7Var.h2;
                HashSet hashSet = co7Var.U1;
                if (hashSet.size() != 0 && bo7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : co7Var.Z1.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    bo7Var.a(arrayList);
                    co7Var.dismiss();
                    return;
                }
                return;
            default:
                co7Var.U1.clear();
                co7Var.P1.d.b(true);
                co7Var.W0(true, false);
                return;
        }
    }
}
