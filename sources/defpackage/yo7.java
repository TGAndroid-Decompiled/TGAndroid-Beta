package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class yo7 implements View.OnClickListener {
    public final byte a;
    public final ep7 b;

    public yo7(ep7 ep7Var, byte b) {
        this.a = b;
        this.b = ep7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                dp7 dp7Var = ep7Var.h2;
                HashSet hashSet = ep7Var.U1;
                if (hashSet.size() != 0 && dp7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : ep7Var.Z1.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    dp7Var.a(arrayList);
                    ep7Var.dismiss();
                    return;
                }
                return;
            default:
                ep7Var.U1.clear();
                ep7Var.P1.d.b(true);
                ep7Var.W0(true, false);
                return;
        }
    }
}
