package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import org.telegram.tgnet.TLRPC;
public final class zba extends wv3 {
    public final lm0 F;
    public final int G;
    public final eca H;

    public zba(eca ecaVar, Context context, kua kuaVar, String str, int i, nvb nvbVar, lm0 lm0Var, int i2) {
        super(context, kuaVar, str, true, i, nvbVar);
        this.H = ecaVar;
        this.F = lm0Var;
        this.G = i2;
    }

    @Override
    public final void b(Editable editable) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        eca ecaVar = this.H;
        k97 k97Var = ecaVar.d2;
        TLRPC.MessageAction messageAction = ecaVar.c2;
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            tL_textWithEntities = new TLRPC.TL_textWithEntities();
            ((TLRPC.TL_messageActionStarGift) messageAction).message = tL_textWithEntities;
        } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = (TLRPC.TL_messageActionGiftCode) messageAction;
            tL_messageActionGiftCode.flags |= 16;
            tL_textWithEntities = new TLRPC.TL_textWithEntities();
            tL_messageActionGiftCode.message = tL_textWithEntities;
        } else if (messageAction instanceof TLRPC.TL_messageActionGiftPremium) {
            TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium = (TLRPC.TL_messageActionGiftPremium) messageAction;
            tL_messageActionGiftPremium.flags |= 16;
            tL_textWithEntities = new TLRPC.TL_textWithEntities();
            tL_messageActionGiftPremium.message = tL_textWithEntities;
        } else {
            return;
        }
        CharSequence[] charSequenceArr = {ecaVar.k2.getText()};
        tL_textWithEntities.entities = yw6.d0(this.G).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        k97Var.M5();
        ecaVar.b2.i0(k97Var, true);
        ecaVar.l2.O(true);
        ecaVar.W0(true);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int M = ul.M(10.0f);
        int measuredWidth = getMeasuredWidth() - ul.M(10.0f);
        int measuredHeight = getMeasuredHeight();
        lm0 lm0Var = this.F;
        lm0Var.setBounds(M, 0, measuredWidth, measuredHeight);
        lm0Var.draw(canvas);
        super.dispatchDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setPadding(ul.M(16.0f), 0, ul.M(12.0f), 0);
        super.onMeasure(i, i2);
    }
}
