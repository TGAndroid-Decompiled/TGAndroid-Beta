package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public final class wf1 extends aa6 {
    public final byte P;
    public final Object Q;

    public wf1(byte b, Context context, Object obj) {
        super(context, null);
        this.P = b;
        this.Q = obj;
    }

    @Override
    public final int a() {
        switch (this.P) {
            case 4:
                return ((UndoView) this.Q).a;
            default:
                return super.a();
        }
    }

    @Override
    public final int c() {
        switch (this.P) {
            case 3:
                Integer num = ((hse) this.Q).d;
                if (num != null) {
                    return num.intValue();
                }
                return super.c();
            default:
                return super.c();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.P;
        Object obj = this.Q;
        switch (b) {
            case 2:
                super.onDraw(canvas);
                ((bh2) obj).f();
                return;
            case 3:
                hse hseVar = (hse) obj;
                hseVar.b();
                super.onDraw(canvas);
                hseVar.a();
                return;
            default:
                super.onDraw(canvas);
                return;
        }
    }

    @Override
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        String str;
        byte b = this.P;
        Object obj = this.Q;
        int i = 0;
        switch (b) {
            case 0:
                if (charSequence != 0) {
                    charSequence = pm.X2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new nq4(ave.j7, ((xf1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    xef[] xefVarArr = (xef[]) charSequence.getSpans(0, charSequence.length(), xef.class);
                    while (i < xefVarArr.length) {
                        charSequence.setSpan(new g41(this, (byte) 1), charSequence.getSpanStart(xefVarArr[i]), charSequence.getSpanEnd(xefVarArr[i]), 33);
                        charSequence.removeSpan(xefVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 1:
                ej1 ej1Var = (ej1) obj;
                if (charSequence != 0) {
                    charSequence = pm.X2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new nq4(ave.j7, ej1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    xef[] xefVarArr2 = (xef[]) charSequence.getSpans(0, charSequence.length(), xef.class);
                    EditTextBoldCursor editTextBoldCursor = ej1Var.x;
                    if (editTextBoldCursor != null && editTextBoldCursor.getText() != null) {
                        str = ej1Var.x.getText().toString();
                    } else {
                        str = "";
                    }
                    while (i < xefVarArr2.length) {
                        charSequence.setSpan(new q1((Object) this, str, (byte) 2), charSequence.getSpanStart(xefVarArr2[i]), charSequence.getSpanEnd(xefVarArr2[i]), 33);
                        charSequence.removeSpan(xefVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 2:
                super.setText(wx3.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                return;
            default:
                super.setText(charSequence, bufferType);
                return;
        }
    }

    public wf1(hse hseVar, Context context, x96 x96Var, wue wueVar) {
        super(context, x96Var, wueVar);
        this.P = (byte) 3;
        this.Q = hseVar;
    }

    public wf1(UndoView undoView, Context context, wue wueVar) {
        super(context, wueVar);
        this.P = (byte) 4;
        this.Q = undoView;
    }
}
