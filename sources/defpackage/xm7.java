package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class xm7 implements View.OnClickListener {
    public final byte a;
    public final cn7 b;

    public xm7(cn7 cn7Var, byte b) {
        this.a = b;
        this.b = cn7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        cn7 cn7Var = this.b;
        switch (b) {
            case 0:
                bn7 bn7Var = cn7Var.h2;
                HashSet hashSet = cn7Var.U1;
                if (hashSet.size() != 0 && bn7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (TLRPC.User user : cn7Var.Z1.values()) {
                        if (hashSet.contains(Long.valueOf(user.id))) {
                            arrayList.add(Long.valueOf(user.id));
                        }
                    }
                    bn7Var.a(arrayList);
                    cn7Var.dismiss();
                    return;
                }
                return;
            default:
                cn7Var.U1.clear();
                cn7Var.P1.d.b(true);
                cn7Var.W0(true, false);
                return;
        }
    }
}
