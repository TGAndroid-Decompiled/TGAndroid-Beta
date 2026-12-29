package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class xz1 extends zm8 {
    public boolean a;
    public final bw6 b;
    public final File c;
    public final yz1 d;

    public xz1(yz1 yz1Var, bw6 bw6Var, File file) {
        this.d = yz1Var;
        this.b = bw6Var;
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
    public final void L(int i, ydf ydfVar, boolean z, int i2, int i3, boolean z2) {
        String str;
        dc7 threadMessage;
        zea zeaVar;
        String str2;
        yv1 yv1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.j2;
        pv1 pv1Var = chatActivityEnterView.N3;
        if (pv1Var != null && (yv1Var = chatActivityEnterView.H3) != null && pv1Var.f) {
            yv1Var.Lc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        bw6 bw6Var = this.b;
        if (!bw6Var.b && (str2 = bw6Var.h) != null) {
            obj.c = str2;
        } else {
            String str3 = bw6Var.I;
            if (str3 != null) {
                obj.c = str3;
            }
        }
        obj.e = bw6Var.c;
        obj.p = bw6Var.d();
        obj.o = bw6Var.b;
        obj.q = bw6Var.i();
        obj.z = bw6Var.m;
        obj.A = bw6Var.P;
        CharSequence charSequence = bw6Var.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        obj.d = str;
        obj.i = bw6Var.n;
        obj.j = bw6Var.r;
        obj.h = bw6Var.x;
        obj.k = ydfVar;
        obj.r = true;
        arrayList.add(obj);
        bw6Var.e();
        this.a = true;
        boolean h = oha.h(obj.d);
        j5 j5Var = chatActivityEnterView.V;
        ne7 ne7Var = null;
        long j = chatActivityEnterView.I3;
        dc7 dc7Var = chatActivityEnterView.L3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        pv1 pv1Var2 = chatActivityEnterView.N3;
        dc7 dc7Var2 = chatActivityEnterView.R2;
        yv1 yv1Var2 = chatActivityEnterView.H3;
        if (yv1Var2 != null) {
            zeaVar = yv1Var2.h7();
        } else {
            zeaVar = null;
        }
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        yv1 yv1Var3 = chatActivityEnterView.H3;
        if (yv1Var3 != null) {
            ne7Var = yv1Var3.D5;
        }
        oha.W(j5Var, arrayList, j, dc7Var, threadMessage, null, pv1Var2, false, false, dc7Var2, null, z, i2, i3, h, null, zeaVar, 0L, false, 0L, sendMonoForumPeerId, ne7Var, null, false);
        zz1 zz1Var = chatActivityEnterView.R3;
        if (zz1Var != null) {
            zz1Var.o(null, true, i2, i3, 0L);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }
}
