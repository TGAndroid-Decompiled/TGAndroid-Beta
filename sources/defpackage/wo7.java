package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class wo7 implements View.OnClickListener {
    public final byte a;
    public final cp7 b;

    public wo7(cp7 cp7Var, byte b) {
        this.a = b;
        this.b = cp7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        cp7 cp7Var = this.b;
        switch (b) {
            case 0:
                bp7 bp7Var = cp7Var.h2;
                HashSet hashSet = cp7Var.U1;
                if (hashSet.size() != 0 && bp7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : cp7Var.Z1.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    bp7Var.a(arrayList);
                    cp7Var.dismiss();
                    return;
                }
                return;
            default:
                cp7Var.U1.clear();
                cp7Var.P1.d.b(true);
                cp7Var.W0(true, false);
                return;
        }
    }
}
