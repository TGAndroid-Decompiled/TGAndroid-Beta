package defpackage;

import android.content.Context;
public final class xha extends dn3 {
    public final yha n;

    public xha(yha yhaVar, Context context, int i, wue wueVar) {
        super(i, wueVar, context, true, true);
        this.n = yhaVar;
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        iqb iqbVar;
        boolean z;
        String str;
        qj5 qj5Var = (qj5) rc9Var.a;
        bia biaVar = this.n.O;
        s8d s8dVar = null;
        if (biaVar.b2 || biaVar.c2) {
            int i2 = ave.Wg;
            int i3 = ave.Og;
            bwe.X(qj5Var.b, i2, null);
            qj5Var.L = i3;
            qj5Var.w.b(ave.v5, i3, ave.w5);
        }
        v1d v1dVar = (v1d) cw6.e0(biaVar.a).m1.get(i);
        bnc bncVar = v1dVar.peer;
        long j = bncVar.user_id;
        if (j != 0) {
            s8dVar = gg7.w1(biaVar.a).b2(Long.valueOf(v1dVar.peer.user_id));
            iqbVar = null;
        } else {
            long j2 = bncVar.channel_id;
            if (j2 != 0) {
                j = -j2;
                iqbVar = gg7.w1(biaVar.a).O0(Long.valueOf(v1dVar.peer.channel_id));
            } else {
                long j3 = bncVar.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    iqbVar = gg7.w1(biaVar.a).O0(Long.valueOf(v1dVar.peer.chat_id));
                } else {
                    iqbVar = null;
                    j = 0;
                }
            }
        }
        boolean z2 = false;
        if (j == qj5Var.getDialogId()) {
            z = true;
        } else {
            z = false;
        }
        qj5Var.setTag(Long.valueOf(j));
        if (s8dVar != null) {
            str = iif.k(s8dVar, true);
        } else if (iqbVar != null) {
            str = iqbVar.title;
        } else {
            str = "";
        }
        qj5Var.a(j, true, str);
        if (biaVar.O1.h(j) >= 0) {
            z2 = true;
        }
        if (qj5Var.x) {
            qj5Var.w.a(z2, z);
        }
    }
}
