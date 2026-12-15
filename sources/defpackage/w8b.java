package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class w8b extends wz0 implements kv7 {
    public final FrameLayout O1;
    public kjc P1;
    public boolean Q1;

    public w8b(Context context, rxb rxbVar) {
        super(context, null, false, false, rxbVar);
        ag9 ag9Var = this.j1;
        int i = this.s0;
        ag9Var.setPadding(i, 0, i, 0);
        this.j1.setOnItemClickListener(new dc9(this, (byte) 15));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        int i2 = vxb.X5;
        p0(i2);
        I(i2);
        this.k1.setTitle(fi6.M0(2131744711, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1 = frameLayout;
        dd6 dd6Var = new dd6(context, rxbVar);
        frameLayout.setPadding(0, bm.M(11.0f), 0, bm.M(11.0f));
        dd6Var.setTextSize(1, 12.0f);
        xyb.X(dd6Var, vxb.v6, rxbVar);
        xyb.G(dd6Var, vxb.Rc, rxbVar);
        dd6Var.setText(bm.Q2(fi6.M0(2131744527, null), -1, 0, new u8b(this, (byte) 1), null));
        dd6Var.setGravity(17);
        dd6Var.setMaxWidth(sm5.a(dd6Var.getText(), dd6Var.getPaint()));
        frameLayout.addView(dd6Var, x2f.e(-2, -1, 17));
        xyb.h(vxb.b5, rxbVar, frameLayout);
        this.b.addView(new on4(getContext()), x2f.c(-1.0f, -1));
        kjc kjcVar = this.P1;
        if (kjcVar != null) {
            kjcVar.O(false);
        }
    }

    @Override
    public final zf9 B0(ag9 ag9Var) {
        kjc kjcVar = new kjc(this.j1, getContext(), this.a, 0, true, new cr8(this, (byte) 29), this.H0);
        this.P1 = kjcVar;
        kjcVar.r = false;
        return kjcVar;
    }

    @Override
    public final void E() {
        super.E();
        ov7.f(this.a).n(this, ov7.y3);
        ov7.f(this.a).n(this, ov7.B3);
    }

    @Override
    public final CharSequence E0() {
        return fi6.M0(2131744711, null);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        kjc kjcVar;
        if ((i == ov7.y3 || i == ov7.B3) && (kjcVar = this.P1) != null) {
            kjcVar.O(true);
        }
    }

    @Override
    public final void show() {
        ws1 ws1Var;
        long j = a7b.v(this.a, false).m().amount;
        e Q = LaunchActivity.Q();
        if (Q instanceof gw1) {
            gw1 gw1Var = (gw1) Q;
            if (gw1Var.U7() && (ws1Var = gw1Var.a0) != null) {
                ws1Var.V();
            }
        }
        super.show();
        ov7.f(this.a).b(this, ov7.y3);
        ov7.f(this.a).b(this, ov7.B3);
    }
}
