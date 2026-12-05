package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class xz1 extends ij8 {
    public boolean a;
    public final ws6 b;
    public final File c;
    public final yz1 d;

    public xz1(yz1 yz1Var, ws6 ws6Var, File file) {
        this.d = yz1Var;
        this.b = ws6Var;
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
    public final void L(int i, emc emcVar, boolean z, int i2, int i3, boolean z2) {
        String str;
        e97 threadMessage;
        vba vbaVar;
        String str2;
        bw1 bw1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        qv1 qv1Var = chatActivityEnterView.K3;
        if (qv1Var != null && (bw1Var = chatActivityEnterView.E3) != null && qv1Var.f) {
            bw1Var.uc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        ws6 ws6Var = this.b;
        if (!ws6Var.b && (str2 = ws6Var.h) != null) {
            obj.c = str2;
        } else {
            String str3 = ws6Var.I;
            if (str3 != null) {
                obj.c = str3;
            }
        }
        obj.e = ws6Var.c;
        obj.p = ws6Var.d();
        obj.o = ws6Var.b;
        obj.q = ws6Var.i();
        obj.z = ws6Var.m;
        obj.A = ws6Var.P;
        CharSequence charSequence = ws6Var.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        obj.d = str;
        obj.i = ws6Var.n;
        obj.j = ws6Var.r;
        obj.h = ws6Var.x;
        obj.k = emcVar;
        obj.r = true;
        arrayList.add(obj);
        ws6Var.e();
        this.a = true;
        boolean h = kea.h(obj.d);
        k5 k5Var = chatActivityEnterView.S;
        qb7 qb7Var = null;
        long j = chatActivityEnterView.F3;
        e97 e97Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        qv1 qv1Var2 = chatActivityEnterView.K3;
        e97 e97Var2 = chatActivityEnterView.O2;
        bw1 bw1Var2 = chatActivityEnterView.E3;
        if (bw1Var2 != null) {
            vbaVar = bw1Var2.X6();
        } else {
            vbaVar = null;
        }
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        bw1 bw1Var3 = chatActivityEnterView.E3;
        if (bw1Var3 != null) {
            qb7Var = bw1Var3.y5;
        }
        kea.W(k5Var, arrayList, j, e97Var, threadMessage, null, qv1Var2, false, false, e97Var2, null, z, i2, i3, h, null, vbaVar, 0L, false, 0L, sendMonoForumPeerId, qb7Var, null, false);
        zz1 zz1Var = chatActivityEnterView.O3;
        if (zz1Var != null) {
            zz1Var.w(null, true, i2, i3, 0L);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }
}
