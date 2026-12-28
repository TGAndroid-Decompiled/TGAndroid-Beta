package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class wz1 extends hl8 {
    public boolean a;
    public final uu6 b;
    public final File c;
    public final xz1 d;

    public wz1(xz1 xz1Var, uu6 uu6Var, File file) {
        this.d = xz1Var;
        this.b = uu6Var;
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
    public final void L(int i, daf dafVar, boolean z, int i2, int i3, boolean z2) {
        String str;
        xa7 threadMessage;
        fda fdaVar;
        String str2;
        yv1 yv1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.j2;
        pv1 pv1Var = chatActivityEnterView.N3;
        if (pv1Var != null && (yv1Var = chatActivityEnterView.H3) != null && pv1Var.f) {
            yv1Var.Jc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        uu6 uu6Var = this.b;
        if (!uu6Var.b && (str2 = uu6Var.h) != null) {
            obj.c = str2;
        } else {
            String str3 = uu6Var.I;
            if (str3 != null) {
                obj.c = str3;
            }
        }
        obj.e = uu6Var.c;
        obj.p = uu6Var.d();
        obj.o = uu6Var.b;
        obj.q = uu6Var.i();
        obj.z = uu6Var.m;
        obj.A = uu6Var.P;
        CharSequence charSequence = uu6Var.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        obj.d = str;
        obj.i = uu6Var.n;
        obj.j = uu6Var.r;
        obj.h = uu6Var.x;
        obj.k = dafVar;
        obj.r = true;
        arrayList.add(obj);
        uu6Var.e();
        this.a = true;
        boolean h = vfa.h(obj.d);
        j5 j5Var = chatActivityEnterView.V;
        hd7 hd7Var = null;
        long j = chatActivityEnterView.I3;
        xa7 xa7Var = chatActivityEnterView.L3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        pv1 pv1Var2 = chatActivityEnterView.N3;
        xa7 xa7Var2 = chatActivityEnterView.R2;
        yv1 yv1Var2 = chatActivityEnterView.H3;
        if (yv1Var2 != null) {
            fdaVar = yv1Var2.h7();
        } else {
            fdaVar = null;
        }
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        yv1 yv1Var3 = chatActivityEnterView.H3;
        if (yv1Var3 != null) {
            hd7Var = yv1Var3.D5;
        }
        vfa.W(j5Var, arrayList, j, xa7Var, threadMessage, null, pv1Var2, false, false, xa7Var2, null, z, i2, i3, h, null, fdaVar, 0L, false, 0L, sendMonoForumPeerId, hd7Var, null, false);
        yz1 yz1Var = chatActivityEnterView.R3;
        if (yz1Var != null) {
            yz1Var.o(null, true, i2, i3, 0L);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }
}
