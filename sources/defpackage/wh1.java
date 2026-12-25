package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
public final class wh1 extends tj6 {
    public final byte P;
    public final Object Q;

    public wh1(byte b, Context context, Object obj) {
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
                Integer num = ((m4c) this.Q).d;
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
                ((hl2) obj).f();
                return;
            case 3:
                m4c m4cVar = (m4c) obj;
                m4cVar.b();
                super.onDraw(canvas);
                m4cVar.a();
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
                        charSequence.setSpan(new dx4(d7c.j7, ((xh1) obj).e.getResourceProvider()), 0, indexOf, 33);
                    }
                    vrc[] vrcVarArr = (vrc[]) charSequence.getSpans(0, charSequence.length(), vrc.class);
                    while (i < vrcVarArr.length) {
                        charSequence.setSpan(new y51(this, (byte) 1), charSequence.getSpanStart(vrcVarArr[i]), charSequence.getSpanEnd(vrcVarArr[i]), 33);
                        charSequence.removeSpan(vrcVarArr[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 1:
                jl1 jl1Var = (jl1) obj;
                if (charSequence != 0) {
                    charSequence = cn.W2(charSequence.toString());
                    int indexOf2 = charSequence.toString().indexOf(10);
                    if (indexOf2 >= 0) {
                        charSequence.replace(indexOf2, indexOf2 + 1, " ");
                        charSequence.setSpan(new dx4(d7c.j7, jl1Var.getResourceProvider()), 0, indexOf2, 33);
                    }
                    vrc[] vrcVarArr2 = (vrc[]) charSequence.getSpans(0, charSequence.length(), vrc.class);
                    EditTextBoldCursor editTextBoldCursor = jl1Var.x;
                    if (editTextBoldCursor != null && editTextBoldCursor.getText() != null) {
                        str = jl1Var.x.getText().toString();
                    } else {
                        str = "";
                    }
                    while (i < vrcVarArr2.length) {
                        charSequence.setSpan(new q1((Object) this, str, (byte) 2), charSequence.getSpanStart(vrcVarArr2[i]), charSequence.getSpanEnd(vrcVarArr2[i]), 33);
                        charSequence.removeSpan(vrcVarArr2[i]);
                        i++;
                    }
                }
                super.setText(charSequence, bufferType);
                return;
            case 2:
                super.setText(s24.m(charSequence, getPaint().getFontMetricsInt(), false, null, 0), bufferType);
                return;
            default:
                super.setText(charSequence, bufferType);
                return;
        }
    }

    public wh1(m4c m4cVar, Context context, qj6 qj6Var, z6c z6cVar) {
        super(context, qj6Var, z6cVar);
        this.P = (byte) 3;
        this.Q = m4cVar;
    }

    public wh1(UndoView undoView, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.P = (byte) 4;
        this.Q = undoView;
    }
}
