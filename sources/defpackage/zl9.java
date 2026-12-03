package defpackage;

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class zl9 implements t42 {
    public final x22 a;
    public final hm9 b;

    public zl9(hm9 hm9Var, x22 x22Var) {
        this.b = hm9Var;
        this.a = x22Var;
    }

    @Override
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        String str2;
        boolean isEmpty = arrayList.isEmpty();
        hm9 hm9Var = this.b;
        if (!isEmpty) {
            hm9Var.Q.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            xn9 xn9Var = hm9Var.Q;
            u87 u87Var = (u87) arrayList3.get(0);
            xn9Var.getClass();
            if (u87Var != null && u87Var.F0() != null) {
                TLRPC.Document F0 = u87Var.F0();
                TLRPC.Message message = u87Var.k;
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
