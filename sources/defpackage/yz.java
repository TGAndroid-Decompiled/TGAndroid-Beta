package defpackage;

import android.view.View;
public final class yz implements View.OnClickListener {
    public final byte a;
    public final k00 b;

    public yz(k00 k00Var, byte b) {
        this.a = b;
        this.b = k00Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        k00 k00Var = this.b;
        switch (b) {
            case 0:
                k00Var.dismiss();
                return;
            case 1:
                int value = k00Var.W1.getValue();
                int e = (int) k00Var.f2.e();
                if (value < e) {
                    cm.C3(k00Var.U1);
                    y40.w(on6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new d51(k00Var.c, k00Var.K0), 2131624083, 36);
                    return;
                }
                k00Var.W0(value);
                return;
            default:
                k00Var.W1.setValueAnimated((int) k00Var.f2.e());
                return;
        }
    }
}
