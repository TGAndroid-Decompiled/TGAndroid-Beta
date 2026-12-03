package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class yl9 implements s42 {
    public final w22 a;
    public final gm9 b;

    public yl9(gm9 gm9Var, w22 w22Var) {
        this.b = gm9Var;
        this.a = w22Var;
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        String str2;
        boolean isEmpty = arrayList.isEmpty();
        gm9 gm9Var = this.b;
        if (!isEmpty) {
            gm9Var.Q.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            xn9 xn9Var = gm9Var.Q;
            s87 s87Var = (s87) arrayList3.get(0);
            xn9Var.getClass();
            if (s87Var != null && s87Var.F0() != null) {
                TLRPC.Document F0 = s87Var.F0();
                TLRPC.Message message = s87Var.k;
                if (message != null) {
                    str2 = message.attachPath;
                } else {
                    str2 = null;
                }
                xn9Var.f2(F0, str2);
            }
        }
        this.a.W(true);
    }

    @Override
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void T() {
    }

    @Override
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
    }
}
