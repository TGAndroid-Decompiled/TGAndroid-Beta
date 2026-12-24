package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class y12 extends wt8 {
    public boolean a;
    public final a27 b;
    public final File c;
    public final z12 d;

    public y12(z12 z12Var, a27 a27Var, File file) {
        this.d = z12Var;
        this.b = a27Var;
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
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        String str;
        fi7 threadMessage;
        pna pnaVar;
        String str2;
        yx1 yx1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.j2;
        nx1 nx1Var = chatActivityEnterView.N3;
        if (nx1Var != null && (yx1Var = chatActivityEnterView.H3) != null && nx1Var.f) {
            yx1Var.Fc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        a27 a27Var = this.b;
        if (!a27Var.b && (str2 = a27Var.h) != null) {
            obj.c = str2;
        } else {
            String str3 = a27Var.I;
            if (str3 != null) {
                obj.c = str3;
            }
        }
        obj.e = a27Var.c;
        obj.p = a27Var.d();
        obj.o = a27Var.b;
        obj.q = a27Var.i();
        obj.z = a27Var.m;
        obj.A = a27Var.P;
        CharSequence charSequence = a27Var.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        obj.d = str;
        obj.i = a27Var.n;
        obj.j = a27Var.r;
        obj.h = a27Var.x;
        obj.k = n0dVar;
        obj.r = true;
        arrayList.add(obj);
        a27Var.e();
        this.a = true;
        boolean h = eqa.h(obj.d);
        k5 k5Var = chatActivityEnterView.V;
        uk7 uk7Var = null;
        long j = chatActivityEnterView.I3;
        fi7 fi7Var = chatActivityEnterView.L3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        nx1 nx1Var2 = chatActivityEnterView.N3;
        fi7 fi7Var2 = chatActivityEnterView.R2;
        yx1 yx1Var2 = chatActivityEnterView.H3;
        if (yx1Var2 != null) {
            pnaVar = yx1Var2.e7();
        } else {
            pnaVar = null;
        }
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        yx1 yx1Var3 = chatActivityEnterView.H3;
        if (yx1Var3 != null) {
            uk7Var = yx1Var3.C5;
        }
        eqa.W(k5Var, arrayList, j, fi7Var, threadMessage, null, nx1Var2, false, false, fi7Var2, null, z, i2, i3, h, null, pnaVar, 0L, false, 0L, sendMonoForumPeerId, uk7Var, null, false);
        a22 a22Var = chatActivityEnterView.R3;
        if (a22Var != null) {
            a22Var.p(null, true, i2, i3, 0L);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }
}
