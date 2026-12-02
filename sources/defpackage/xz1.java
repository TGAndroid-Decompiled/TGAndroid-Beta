package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class xz1 extends bi8 {
    public boolean a;
    public final ls6 b;
    public final File c;
    public final yz1 d;

    public xz1(yz1 yz1Var, ls6 ls6Var, File file) {
        this.d = yz1Var;
        this.b = ls6Var;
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
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        String str;
        t87 threadMessage;
        naa naaVar;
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
        ls6 ls6Var = this.b;
        if (!ls6Var.b && (str2 = ls6Var.h) != null) {
            obj.c = str2;
        } else {
            String str3 = ls6Var.I;
            if (str3 != null) {
                obj.c = str3;
            }
        }
        obj.e = ls6Var.c;
        obj.p = ls6Var.d();
        obj.o = ls6Var.b;
        obj.q = ls6Var.i();
        obj.z = ls6Var.m;
        obj.A = ls6Var.P;
        CharSequence charSequence = ls6Var.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        obj.d = str;
        obj.i = ls6Var.n;
        obj.j = ls6Var.r;
        obj.h = ls6Var.x;
        obj.k = pkcVar;
        obj.r = true;
        arrayList.add(obj);
        ls6Var.e();
        this.a = true;
        boolean h = dda.h(obj.d);
        k5 k5Var = chatActivityEnterView.S;
        eb7 eb7Var = null;
        long j = chatActivityEnterView.F3;
        t87 t87Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        qv1 qv1Var2 = chatActivityEnterView.K3;
        t87 t87Var2 = chatActivityEnterView.O2;
        bw1 bw1Var2 = chatActivityEnterView.E3;
        if (bw1Var2 != null) {
            naaVar = bw1Var2.X6();
        } else {
            naaVar = null;
        }
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        bw1 bw1Var3 = chatActivityEnterView.E3;
        if (bw1Var3 != null) {
            eb7Var = bw1Var3.y5;
        }
        dda.W(k5Var, arrayList, j, t87Var, threadMessage, null, qv1Var2, false, false, t87Var2, null, z, i2, i3, h, null, naaVar, 0L, false, 0L, sendMonoForumPeerId, eb7Var, null, false);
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
