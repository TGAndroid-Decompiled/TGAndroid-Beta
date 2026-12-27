package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class vx9 implements p62 {
    public final t42 a;
    public final ey9 b;

    public vx9(ey9 ey9Var, t42 t42Var) {
        this.b = ey9Var;
        this.a = t42Var;
    }

    @Override
    public final void D() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        String str2;
        boolean isEmpty = arrayList.isEmpty();
        ey9 ey9Var = this.b;
        if (!isEmpty) {
            ey9Var.T.g2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            uz9 uz9Var = ey9Var.T;
            vh7 vh7Var = (vh7) arrayList3.get(0);
            uz9Var.getClass();
            if (vh7Var != null && vh7Var.I0() != null) {
                TLRPC.Document I0 = vh7Var.I0();
                TLRPC.Message message = vh7Var.k;
                if (message != null) {
                    str2 = message.attachPath;
                } else {
                    str2 = null;
                }
                uz9Var.h2(I0, str2);
            }
        }
        this.a.V(true);
    }

    @Override
    public final void Y() {
    }

    @Override
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
    }
}
