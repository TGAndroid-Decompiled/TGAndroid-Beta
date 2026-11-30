package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class yy1 extends gg8 {
    public boolean a;
    public final uq6 b;
    public final File c;
    public final zy1 d;

    public yy1(zy1 zy1Var, uq6 uq6Var, File file) {
        this.d = zy1Var;
        this.b = uq6Var;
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
    public final void L(int i, nic nicVar, boolean z, int i2, int i3, boolean z2) {
        String str;
        a77 threadMessage;
        u8a u8aVar;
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
        uq6 uq6Var = this.b;
        if (!uq6Var.b && (str2 = uq6Var.h) != null) {
            obj.c = str2;
        } else {
            String str3 = uq6Var.I;
            if (str3 != null) {
                obj.c = str3;
            }
        }
        obj.e = uq6Var.c;
        obj.p = uq6Var.d();
        obj.o = uq6Var.b;
        obj.q = uq6Var.i();
        obj.z = uq6Var.m;
        obj.A = uq6Var.P;
        CharSequence charSequence = uq6Var.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        obj.d = str;
        obj.i = uq6Var.n;
        obj.j = uq6Var.r;
        obj.h = uq6Var.x;
        obj.k = nicVar;
        obj.r = true;
        arrayList.add(obj);
        uq6Var.e();
        this.a = true;
        boolean h = kba.h(obj.d);
        k5 k5Var = chatActivityEnterView.S;
        k97 k97Var = null;
        long j = chatActivityEnterView.F3;
        a77 a77Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        ru1 ru1Var2 = chatActivityEnterView.K3;
        a77 a77Var2 = chatActivityEnterView.O2;
        cv1 cv1Var2 = chatActivityEnterView.E3;
        if (cv1Var2 != null) {
            u8aVar = cv1Var2.W6();
        } else {
            u8aVar = null;
        }
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        cv1 cv1Var3 = chatActivityEnterView.E3;
        if (cv1Var3 != null) {
            k97Var = cv1Var3.y5;
        }
        kba.W(k5Var, arrayList, j, a77Var, threadMessage, null, ru1Var2, false, false, a77Var2, null, z, i2, i3, h, null, u8aVar, 0L, false, 0L, sendMonoForumPeerId, k97Var, null, false);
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
