package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;
public final class wg3 extends s7b {
    public final e17 M;

    public wg3(Context context, long j, e17 e17Var) {
        super(context);
        this.M = e17Var;
        this.a = new RectF();
        this.f = 0.0f;
        wo woVar = new wo(false, true, true);
        this.r = woVar;
        wo woVar2 = new wo(false, true, false);
        this.s = woVar2;
        woVar.setCallback(this);
        woVar2.setCallback(this);
        this.n = Long.valueOf(j);
        nd0 nd0Var = new nd0((wue) null);
        nd0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.n0(this);
        if (j == Long.MAX_VALUE) {
            this.w = rf6.M0(2131752590, null);
            nd0Var.f(14);
            imageReceiver.S(null, nd0Var, null);
            return;
        }
        String G = nth.G(imageReceiver, nd0Var, gg7.w1(zhf.w0).f2(j));
        this.w = G;
        this.w = wx3.m(G, null, false, null, 0);
    }

    @Override
    public final void b() {
        e17 e17Var = this.M;
        h81 h81Var = (h81) e17Var.c;
        h81Var.d0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((a81) e17Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        h81Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
