package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class vz1 extends kn8 {
    public boolean a;
    public final xv6 b;
    public final File c;
    public final wz1 d;

    public vz1(wz1 wz1Var, xv6 xv6Var, File file) {
        this.d = wz1Var;
        this.b = xv6Var;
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
    public final void L(int i, fsc fscVar, boolean z, int i2, int i3, boolean z2) {
        String str;
        fc7 threadMessage;
        zfa zfaVar;
        String str2;
        zv1 zv1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        ov1 ov1Var = chatActivityEnterView.K3;
        if (ov1Var != null && (zv1Var = chatActivityEnterView.E3) != null && ov1Var.f) {
            zv1Var.wc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        xv6 xv6Var = this.b;
        if (!xv6Var.b && (str2 = xv6Var.h) != null) {
            obj.c = str2;
        } else {
            String str3 = xv6Var.I;
            if (str3 != null) {
                obj.c = str3;
            }
        }
        obj.e = xv6Var.c;
        obj.p = xv6Var.d();
        obj.o = xv6Var.b;
        obj.q = xv6Var.i();
        obj.z = xv6Var.m;
        obj.A = xv6Var.P;
        CharSequence charSequence = xv6Var.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        obj.d = str;
        obj.i = xv6Var.n;
        obj.j = xv6Var.r;
        obj.h = xv6Var.x;
        obj.k = fscVar;
        obj.r = true;
        arrayList.add(obj);
        xv6Var.e();
        this.a = true;
        boolean h = pia.h(obj.d);
        k5 k5Var = chatActivityEnterView.S;
        te7 te7Var = null;
        long j = chatActivityEnterView.F3;
        fc7 fc7Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        ov1 ov1Var2 = chatActivityEnterView.K3;
        fc7 fc7Var2 = chatActivityEnterView.O2;
        zv1 zv1Var2 = chatActivityEnterView.E3;
        if (zv1Var2 != null) {
            zfaVar = zv1Var2.W6();
        } else {
            zfaVar = null;
        }
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        zv1 zv1Var3 = chatActivityEnterView.E3;
        if (zv1Var3 != null) {
            te7Var = zv1Var3.z5;
        }
        pia.W(k5Var, arrayList, j, fc7Var, threadMessage, null, ov1Var2, false, false, fc7Var2, null, z, i2, i3, h, null, zfaVar, 0L, false, 0L, sendMonoForumPeerId, te7Var, null, false);
        xz1 xz1Var = chatActivityEnterView.O3;
        if (xz1Var != null) {
            xz1Var.u(null, true, i2, i3, 0L);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }
}
