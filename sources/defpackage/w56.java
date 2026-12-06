package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class w56 implements mkc {
    public final byte a;
    public final int b;
    public final String c;
    public final Object d;
    public final Object e;
    public final Object f;

    public w56(Object obj, Object obj2, Object obj3, int i, String str, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = i;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        TLRPC.User user;
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                qh7 qh7Var = (qh7) obj3;
                p11 p11Var = (p11) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.C1;
                if (l != null && l.longValue() > 0 && l.longValue() != Long.MAX_VALUE) {
                    user = qh7Var.X1(l);
                } else {
                    user = null;
                }
                int i = this.b;
                if (user != null && !ijc.D(user)) {
                    launchActivity.X(i, user, this.c, p11Var);
                    return;
                }
                if (p11Var != null) {
                    p11Var.b();
                }
                if (user != null) {
                    launchActivity.m0(i, user.id, null);
                    return;
                }
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    pvb.x(null, 2131747813, h41.b0(Q), null);
                    return;
                }
                return;
            default:
                Context context = (Context) obj3;
                nvb nvbVar = (nvb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ((boolean[]) obj4)[0] = false;
                if (arrayList != null) {
                    new vya(context, nvbVar, this.b, this.c, arrayList, false).show();
                    return;
                }
                return;
        }
    }
}
