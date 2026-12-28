package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;
public final class yca extends dx3 {
    public final in0 I;
    public final int J;
    public final dda K;

    public yca(dda ddaVar, Context context, zua zuaVar, String str, int i, wie wieVar, in0 in0Var, int i2) {
        super(context, zuaVar, str, true, i, wieVar);
        this.K = ddaVar;
        this.I = in0Var;
        this.J = i2;
    }

    @Override
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        dda ddaVar = this.K;
        xa7 xa7Var = ddaVar.g2;
        ibc ibcVar = ddaVar.f2;
        if (ibcVar instanceof cec) {
            tL_textWithEntities = new TLRPC.TL_textWithEntities();
            ((cec) ibcVar).message = tL_textWithEntities;
        } else if (ibcVar instanceof mcc) {
            mcc mccVar = (mcc) ibcVar;
            mccVar.flags |= 16;
            tL_textWithEntities = new TLRPC.TL_textWithEntities();
            mccVar.message = tL_textWithEntities;
        } else if (ibcVar instanceof ncc) {
            ncc nccVar = (ncc) ibcVar;
            nccVar.flags |= 16;
            tL_textWithEntities = new TLRPC.TL_textWithEntities();
            nccVar.message = tL_textWithEntities;
        } else {
            return;
        }
        CharSequence[] charSequenceArr = {ddaVar.n2.getText()};
        tL_textWithEntities.entities = sy6.e0(this.J).Z(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        xa7Var.a6();
        ddaVar.e2.e0(xa7Var, true);
        ddaVar.o2.O(true);
        ddaVar.X0(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = nm.M(10.0f);
        int measuredWidth = getMeasuredWidth() - nm.M(10.0f);
        int measuredHeight = getMeasuredHeight();
        in0 in0Var = this.I;
        in0Var.setBounds(M, 0, measuredWidth, measuredHeight);
        in0Var.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(nm.M(16.0f), 0, nm.M(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
