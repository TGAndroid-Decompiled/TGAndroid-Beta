package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class w92 extends fpb {
    public final ca2 E;
    public ValueAnimator x;
    public int y;

    public w92(ca2 ca2Var, Context context, trb trbVar) {
        super(12, trbVar, context);
        this.E = ca2Var;
        this.y = -1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            ca2 ca2Var = this.E;
            if (ca2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < ca2Var.n.getChildCount(); i5++) {
                    View childAt = ca2Var.n.getChildAt(i5);
                    if (z2) {
                        arrayList.add(childAt);
                    } else if (childAt == this) {
                        z2 = true;
                    }
                }
                float height = this.y - getHeight();
                ValueAnimator valueAnimator = this.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new sm1(arrayList, height, (byte) 4));
                this.x.setInterpolator(v43.h);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
        this.y = getHeight();
    }

    @Override
    public final void setText(CharSequence charSequence) {
        String str;
        if (charSequence != 0) {
            charSequence = hl.T2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            ca2 ca2Var = this.E;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                charSequence.setSpan(new kp4(xrb.p7, ca2.Y(ca2Var)), 0, indexOf, 33);
            }
            xbc[] xbcVarArr = (xbc[]) charSequence.getSpans(0, charSequence.length(), xbc.class);
            l7 l7Var = ca2Var.b;
            if (l7Var != null && l7Var.getText() != null) {
                str = ca2Var.b.getText().toString();
            } else {
                str = "";
            }
            for (int i = 0; i < xbcVarArr.length; i++) {
                charSequence.setSpan(new r1((Object) this, str, (byte) 4), charSequence.getSpanStart(xbcVarArr[i]), charSequence.getSpanEnd(xbcVarArr[i]), 33);
                charSequence.removeSpan(xbcVarArr[i]);
            }
        }
        super.setText(charSequence);
    }
}
