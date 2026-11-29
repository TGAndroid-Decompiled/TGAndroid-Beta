package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class vz1 extends if8 {
    public boolean a;
    public final lq6 b;
    public final File c;
    public final wz1 d;

    public vz1(wz1 wz1Var, lq6 lq6Var, File file) {
        this.d = wz1Var;
        this.b = lq6Var;
        this.c = file;
    }

    @Override
    public final void F() {
        if (!this.a) {
            try {
                this.c.delete();
            } catch (Throwable unused) {
            }
        }
    }

    @Override
    public final void L(int i, qhc qhcVar, boolean z, int i2, int i3, boolean z2) {
        String str;
        s67 threadMessage;
        u7a u7aVar;
        String str2;
        zv1 zv1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        ov1 ov1Var = chatActivityEnterView.K3;
        if (ov1Var != null && (zv1Var = chatActivityEnterView.E3) != null && ov1Var.f) {
            zv1Var.vc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        lq6 lq6Var = this.b;
        if (!lq6Var.b && (str2 = lq6Var.h) != null) {
            obj.c = str2;
        } else {
            String str3 = lq6Var.I;
            if (str3 != null) {
                obj.c = str3;
            }
        }
        obj.e = lq6Var.c;
        obj.p = lq6Var.d();
        obj.o = lq6Var.b;
        obj.q = lq6Var.i();
        obj.z = lq6Var.m;
        obj.A = lq6Var.P;
        CharSequence charSequence = lq6Var.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        obj.d = str;
        obj.i = lq6Var.n;
        obj.j = lq6Var.r;
        obj.h = lq6Var.x;
        obj.k = qhcVar;
        obj.r = true;
        arrayList.add(obj);
        lq6Var.e();
        this.a = true;
        boolean h = jaa.h(obj.d);
        k5 k5Var = chatActivityEnterView.S;
        e97 e97Var = null;
        long j = chatActivityEnterView.F3;
        s67 s67Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        ov1 ov1Var2 = chatActivityEnterView.K3;
        s67 s67Var2 = chatActivityEnterView.O2;
        zv1 zv1Var2 = chatActivityEnterView.E3;
        if (zv1Var2 != null) {
            u7aVar = zv1Var2.X6();
        } else {
            u7aVar = null;
        }
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        zv1 zv1Var3 = chatActivityEnterView.E3;
        if (zv1Var3 != null) {
            e97Var = zv1Var3.y5;
        }
        jaa.W(k5Var, arrayList, j, s67Var, threadMessage, null, ov1Var2, false, false, s67Var2, null, z, i2, i3, h, null, u7aVar, 0L, false, 0L, sendMonoForumPeerId, e97Var, null, false);
        xz1 xz1Var = chatActivityEnterView.O3;
        if (xz1Var != null) {
            xz1Var.w(null, true, i2, i3, 0L);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }
}
