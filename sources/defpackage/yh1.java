package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public final class yh1 extends vj6 {
    public final byte P;
    public final Object Q;

    public yh1(byte b, Context context, Object obj) {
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
                Integer num = ((s5c) this.Q).d;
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
                ((jl2) obj).f();
                return;
            case 3:
                s5c s5cVar = (s5c) obj;
                s5cVar.b();
                super.onDraw(canvas);
                s5cVar.a();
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
                    charSequence = cn.W2(charSequence.toString());
                    int indexOf = charSequence.toString().indexOf(10);
                    if (indexOf >= 0) {
                        charSequence.replace(indexOf, indexOf + 1, " ");
                        charSequence.setSpan(new fx4(l8c.j7, ((zh1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    etc[] etcVarArr = (etc[]) charSequence.getSpans(0, charSequence.length(), etc.class);
                    while (i < etcVarArr.length) {
                        charSequence.setSpan(new a61(this, (byte) 1), charSequence.getSpanStart(etcVarArr[i]), charSequence.getSpanEnd(etcVarArr[i]), 33);
                        charSequence.removeSpan(etcVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 1:
                ll1 ll1Var = (ll1) obj;
                if (charSequence != 0) {
                    charSequence = cn.W2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new fx4(l8c.j7, ll1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    etc[] etcVarArr2 = (etc[]) charSequence.getSpans(0, charSequence.length(), etc.class);
                    EditTextBoldCursor editTextBoldCursor = ll1Var.x;
                    if (editTextBoldCursor != null && editTextBoldCursor.getText() != null) {
                        str = ll1Var.x.getText().toString();
                    } else {
                        str = "";
                    }
                    while (i < etcVarArr2.length) {
                        charSequence.setSpan(new q1((Object) this, str, (byte) 2), charSequence.getSpanStart(etcVarArr2[i]), charSequence.getSpanEnd(etcVarArr2[i]), 33);
                        charSequence.removeSpan(etcVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 2:
                super.setText(u24.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                return;
            default:
                super.setText(charSequence, bufferType);
                return;
        }
    }

    public yh1(s5c s5cVar, Context context, sj6 sj6Var, h8c h8cVar) {
        super(context, sj6Var, h8cVar);
        this.P = (byte) 3;
        this.Q = s5cVar;
    }

    public yh1(UndoView undoView, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.P = (byte) 4;
        this.Q = undoView;
    }
}
