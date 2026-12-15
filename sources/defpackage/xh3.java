package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;
public final class xh3 extends afb {
    public final u37 J;

    public xh3(Context context, long j, u37 u37Var) {
        super(context);
        this.J = u37Var;
        this.a = new RectF();
        this.f = 0.0f;
        io ioVar = new io(false, true, true);
        this.r = ioVar;
        io ioVar2 = new io(false, true, false);
        this.s = ioVar2;
        ioVar.setCallback(this);
        ioVar2.setCallback(this);
        this.n = Long.valueOf(j);
        ad0 ad0Var = new ad0((yxb) null);
        ad0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.p0(this);
        if (j == Long.MAX_VALUE) {
            this.w = hi6.M0(2131752622, null);
            ad0Var.f(14);
            imageReceiver.U(null, ad0Var, null);
            return;
        }
        String G = si3.G(imageReceiver, ad0Var, lj7.s1(dlc.t0).b2(j));
        this.w = G;
        this.w = qy3.m(G, null, false, null, 0);
    }

    @Override
    public final void b() {
        u37 u37Var = this.J;
        l81 l81Var = (l81) u37Var.c;
        l81Var.a0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((f81) u37Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        l81Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
