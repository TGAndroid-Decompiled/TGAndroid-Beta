package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class yz1 extends bi8 {
    public boolean a;
    public final ms6 b;
    public final File c;
    public final zz1 d;

    public yz1(zz1 zz1Var, ms6 ms6Var, File file) {
        this.d = zz1Var;
        this.b = ms6Var;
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
        u87 threadMessage;
        naa naaVar;
        String str2;
        cw1 cw1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        rv1 rv1Var = chatActivityEnterView.K3;
        if (rv1Var != null && (cw1Var = chatActivityEnterView.E3) != null && rv1Var.f) {
            cw1Var.tc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        ?? obj = new Object();
        ms6 ms6Var = this.b;
        if (!ms6Var.b && (str2 = ms6Var.h) != null) {
            obj.c = str2;
        } else {
            String str3 = ms6Var.I;
            if (str3 != null) {
                obj.c = str3;
            }
        }
        obj.e = ms6Var.c;
        obj.p = ms6Var.d();
        obj.o = ms6Var.b;
        obj.q = ms6Var.i();
        obj.z = ms6Var.m;
        obj.A = ms6Var.P;
        CharSequence charSequence = ms6Var.a;
        if (charSequence != null) {
            str = charSequence.toString();
        } else {
            str = null;
        }
        obj.d = str;
        obj.i = ms6Var.n;
        obj.j = ms6Var.r;
        obj.h = ms6Var.x;
        obj.k = pkcVar;
        obj.r = true;
        arrayList.add(obj);
        ms6Var.e();
        this.a = true;
        boolean h = dda.h(obj.d);
        k5 k5Var = chatActivityEnterView.S;
        fb7 fb7Var = null;
        long j = chatActivityEnterView.F3;
        u87 u87Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        rv1 rv1Var2 = chatActivityEnterView.K3;
        u87 u87Var2 = chatActivityEnterView.O2;
        cw1 cw1Var2 = chatActivityEnterView.E3;
        if (cw1Var2 != null) {
            naaVar = cw1Var2.X6();
        } else {
            naaVar = null;
        }
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        cw1 cw1Var3 = chatActivityEnterView.E3;
        if (cw1Var3 != null) {
            fb7Var = cw1Var3.y5;
        }
        dda.W(k5Var, arrayList, j, u87Var, threadMessage, null, rv1Var2, false, false, u87Var2, null, z, i2, i3, h, null, naaVar, 0L, false, 0L, sendMonoForumPeerId, fb7Var, null, false);
        a02 a02Var = chatActivityEnterView.O3;
        if (a02Var != null) {
            a02Var.w(null, true, i2, i3, 0L);
        }
    }

    @Override
    public final boolean h() {
        return false;
    }
}
