package defpackage;

import android.view.View;
public final class x00 implements View.OnClickListener {
    public final byte a;
    public final i10 b;

    public x00(i10 i10Var, byte b) {
        this.a = b;
        this.b = i10Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        i10 i10Var = this.b;
        switch (b) {
            case 0:
                i10Var.dismiss();
                return;
            case 1:
                int value = i10Var.W1.getValue();
                int e = (int) i10Var.f2.e();
                if (value < e) {
                    an.E3(i10Var.U1);
                    w50.w(qo6.G(e, "Gift2AuctionMinimumBidIncreased", new Object[0]), new x51(i10Var.c, i10Var.K0), 2131624084, 36);
                    return;
                }
                i10Var.X0(value);
                return;
            default:
                i10Var.W1.setValueAnimated((int) i10Var.f2.e());
                return;
        }
    }
}
