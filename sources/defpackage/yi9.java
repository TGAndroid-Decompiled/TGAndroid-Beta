package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class yi9 implements p32 {
    public final s12 a;
    public final gj9 b;

    public yi9(gj9 gj9Var, s12 s12Var) {
        this.b = gj9Var;
        this.a = s12Var;
    }

    @Override
    public final void k(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        String str2;
        boolean isEmpty = arrayList.isEmpty();
        gj9 gj9Var = this.b;
        if (!isEmpty) {
            gj9Var.Q.a2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            xk9 xk9Var = gj9Var.Q;
            y57 y57Var = (y57) arrayList3.get(0);
            xk9Var.getClass();
            if (y57Var != null && y57Var.F0() != null) {
                TLRPC.Document F0 = y57Var.F0();
                TLRPC.Message message = y57Var.k;
                if (message != null) {
                    str2 = message.attachPath;
                } else {
                    str2 = null;
                }
                xk9Var.b2(F0, str2);
            }
        }
        this.a.a(true);
    }

    @Override
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void R() {
    }

    @Override
    public final void m(ArrayList arrayList, boolean z, int i, long j) {
    }
}
