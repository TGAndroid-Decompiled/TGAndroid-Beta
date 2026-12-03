package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class xz1 extends ai8 {
    public boolean a;
    public final ks6 b;
    public final File c;
    public final yz1 d;

    public xz1(yz1 yz1Var, ks6 ks6Var, File file) {
        this.d = yz1Var;
        this.b = ks6Var;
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
    public final void L(int i, okc okcVar, boolean z, int i2, int i3, boolean z2) {
        String str;
        s87 threadMessage;
        maa maaVar;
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
        ks6 ks6Var = this.b;
        if (!ks6Var.b && (str2 = ks6Var.h) != null) {
            obj.c = str2;
        } else {
            String str3 = ks6Var.I;
            if (str3 != null) {
                obj.c = str3;
            }
        }
        obj.e = ks6Var.c;
        obj.p = ks6Var.d();
        obj.o = ks6Var.b;
        obj.q = ks6Var.i();
        obj.z = ks6Var.m;
        obj.A = ks6Var.P;
        CharSequence charSequence = ks6Var.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        obj.d = str;
        obj.i = ks6Var.n;
        obj.j = ks6Var.r;
        obj.h = ks6Var.x;
        obj.k = okcVar;
        obj.r = true;
        arrayList.add(obj);
        ks6Var.e();
        this.a = true;
        boolean h = cda.h(obj.d);
        k5 k5Var = chatActivityEnterView.S;
        db7 db7Var = null;
        long j = chatActivityEnterView.F3;
        s87 s87Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        qv1 qv1Var2 = chatActivityEnterView.K3;
        s87 s87Var2 = chatActivityEnterView.O2;
        bw1 bw1Var2 = chatActivityEnterView.E3;
        if (bw1Var2 != null) {
            maaVar = bw1Var2.X6();
        } else {
            maaVar = null;
        }
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        bw1 bw1Var3 = chatActivityEnterView.E3;
        if (bw1Var3 != null) {
            db7Var = bw1Var3.y5;
        }
        cda.W(k5Var, arrayList, j, s87Var, threadMessage, null, qv1Var2, false, false, s87Var2, null, z, i2, i3, h, null, maaVar, 0L, false, 0L, sendMonoForumPeerId, db7Var, null, false);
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
