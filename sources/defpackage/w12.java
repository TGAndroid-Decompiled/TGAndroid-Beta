package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class w12 extends ws8 {
    public boolean a;
    public final l17 b;
    public final File c;
    public final x12 d;

    public w12(x12 x12Var, l17 l17Var, File file) {
        this.d = x12Var;
        this.b = l17Var;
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
    public final void L(int i, bzc bzcVar, boolean z, int i2, int i3, boolean z2) {
        String str;
        qh7 threadMessage;
        pma pmaVar;
        String str2;
        wx1 wx1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.j2;
        lx1 lx1Var = chatActivityEnterView.N3;
        if (lx1Var != null && (wx1Var = chatActivityEnterView.H3) != null && lx1Var.f) {
            wx1Var.Gc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        l17 l17Var = this.b;
        if (!l17Var.b && (str2 = l17Var.h) != null) {
            obj.c = str2;
        } else {
            String str3 = l17Var.I;
            if (str3 != null) {
                obj.c = str3;
            }
        }
        obj.e = l17Var.c;
        obj.p = l17Var.d();
        obj.o = l17Var.b;
        obj.q = l17Var.i();
        obj.z = l17Var.m;
        obj.A = l17Var.P;
        CharSequence charSequence = l17Var.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        obj.d = str;
        obj.i = l17Var.n;
        obj.j = l17Var.r;
        obj.h = l17Var.x;
        obj.k = bzcVar;
        obj.r = true;
        arrayList.add(obj);
        l17Var.e();
        this.a = true;
        boolean h = epa.h(obj.d);
        k5 k5Var = chatActivityEnterView.V;
        fk7 fk7Var = null;
        long j = chatActivityEnterView.I3;
        qh7 qh7Var = chatActivityEnterView.L3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        lx1 lx1Var2 = chatActivityEnterView.N3;
        qh7 qh7Var2 = chatActivityEnterView.R2;
        wx1 wx1Var2 = chatActivityEnterView.H3;
        if (wx1Var2 != null) {
            pmaVar = wx1Var2.e7();
        } else {
            pmaVar = null;
        }
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        wx1 wx1Var3 = chatActivityEnterView.H3;
        if (wx1Var3 != null) {
            fk7Var = wx1Var3.C5;
        }
        epa.W(k5Var, arrayList, j, qh7Var, threadMessage, null, lx1Var2, false, false, qh7Var2, null, z, i2, i3, h, null, pmaVar, 0L, false, 0L, sendMonoForumPeerId, fk7Var, null, false);
        y12 y12Var = chatActivityEnterView.R3;
        if (y12Var != null) {
            y12Var.p(null, true, i2, i3, 0L);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }
}
