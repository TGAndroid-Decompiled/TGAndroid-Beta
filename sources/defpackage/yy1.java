package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class yy1 extends ye8 {
    public boolean a;
    public final rp6 b;
    public final File c;
    public final zy1 d;

    public yy1(zy1 zy1Var, rp6 rp6Var, File file) {
        this.d = zy1Var;
        this.b = rp6Var;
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
    public final void L(int i, fhc fhcVar, boolean z, int i2, int i3, boolean z2) {
        String str;
        y57 threadMessage;
        n7a n7aVar;
        String str2;
        cv1 cv1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        ru1 ru1Var = chatActivityEnterView.K3;
        if (ru1Var != null && (cv1Var = chatActivityEnterView.E3) != null && ru1Var.f) {
            cv1Var.tc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        rp6 rp6Var = this.b;
        if (!rp6Var.b && (str2 = rp6Var.h) != null) {
            obj.c = str2;
        } else {
            String str3 = rp6Var.I;
            if (str3 != null) {
                obj.c = str3;
            }
        }
        obj.e = rp6Var.c;
        obj.p = rp6Var.d();
        obj.o = rp6Var.b;
        obj.q = rp6Var.j();
        obj.z = rp6Var.m;
        obj.A = rp6Var.P;
        CharSequence charSequence = rp6Var.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        obj.d = str;
        obj.i = rp6Var.n;
        obj.j = rp6Var.r;
        obj.h = rp6Var.x;
        obj.k = fhcVar;
        obj.r = true;
        arrayList.add(obj);
        rp6Var.e();
        this.a = true;
        boolean h = eaa.h(obj.d);
        k5 k5Var = chatActivityEnterView.S;
        i87 i87Var = null;
        long j = chatActivityEnterView.F3;
        y57 y57Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        ru1 ru1Var2 = chatActivityEnterView.K3;
        y57 y57Var2 = chatActivityEnterView.O2;
        cv1 cv1Var2 = chatActivityEnterView.E3;
        if (cv1Var2 != null) {
            n7aVar = cv1Var2.W6();
        } else {
            n7aVar = null;
        }
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        cv1 cv1Var3 = chatActivityEnterView.E3;
        if (cv1Var3 != null) {
            i87Var = cv1Var3.y5;
        }
        eaa.W(k5Var, arrayList, j, y57Var, threadMessage, null, ru1Var2, false, false, y57Var2, null, z, i2, i3, h, null, n7aVar, 0L, false, 0L, sendMonoForumPeerId, i87Var, null, false);
        az1 az1Var = chatActivityEnterView.O3;
        if (az1Var != null) {
            az1Var.x(null, true, i2, i3, 0L);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }
}
