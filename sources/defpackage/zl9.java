package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class zl9 implements s42 {
    public final w22 a;
    public final hm9 b;

    public zl9(hm9 hm9Var, w22 w22Var) {
        this.b = hm9Var;
        this.a = w22Var;
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        String str2;
        boolean isEmpty = arrayList.isEmpty();
        hm9 hm9Var = this.b;
        if (!isEmpty) {
            hm9Var.Q.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            yn9 yn9Var = hm9Var.Q;
            t87 t87Var = (t87) arrayList3.get(0);
            yn9Var.getClass();
            if (t87Var != null && t87Var.F0() != null) {
                TLRPC.Document F0 = t87Var.F0();
                TLRPC.Message message = t87Var.k;
                if (message != null) {
                    str2 = message.attachPath;
                } else {
                    str2 = null;
                }
                yn9Var.f2(F0, str2);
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
            ve4.g(e, true);
        }
    }

    @Override
    public final void T() {
    }

    @Override
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
    }
}
