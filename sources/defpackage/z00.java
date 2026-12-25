package defpackage;

import android.view.View;
public final class z00 implements View.OnClickListener {
    public final byte a;
    public final k10 b;

    public z00(k10 k10Var, byte b) {
        this.a = b;
        this.b = k10Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        k10 k10Var = this.b;
        switch (b) {
            case 0:
                k10Var.dismiss();
                return;
            case 1:
                int value = k10Var.W1.getValue();
                int e = (int) k10Var.f2.e();
                if (value < e) {
                    cn.D3(k10Var.U1);
                    y50.w(uo6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new b61(k10Var.c, k10Var.K0), 2131624084, 36);
                    return;
                }
                k10Var.X0(value);
                return;
            default:
                k10Var.W1.setValueAnimated((int) k10Var.f2.e());
                return;
        }
    }
}
