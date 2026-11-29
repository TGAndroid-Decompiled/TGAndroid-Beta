package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class xn2 extends FrameLayout {
    public final TextView a;
    public final un2 b;
    public final EditTextBoldCursor c;
    public byte d;
    public boolean e;
    public final zn2 f;

    public xn2(zn2 zn2Var, Context context) {
        super(context);
        this.f = zn2Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hm.o());
        addView(textView, dve.d(-2, -2.0f, 3, 8.0f, 0.0f, 8.0f, 0.0f));
        un2 un2Var = new un2(zn2Var, context);
        this.b = un2Var;
        addView(un2Var, dve.d(-1, -1.0f, 3, 0.0f, 16.0f, 78.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(brb.b0(hm.L(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(nd6.M0(2131751287, null), 6);
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(hm.o());
        editTextBoldCursor.addTextChangedListener(new qz(this));
        editTextBoldCursor.setOnFocusChangeListener(new ut0(this, (byte) 2));
        editTextBoldCursor.setOnEditorActionListener(new mi((byte) 2));
        addView(editTextBoldCursor, dve.e(72, 36, 85));
    }

    public final void a(int i) {
        this.d = i;
        this.b.c = i;
        TextView textView = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    textView.setText(nd6.M0(2131747362, null).toUpperCase());
                }
            } else {
                textView.setText(nd6.M0(2131747361, null).toUpperCase());
            }
        } else {
            textView.setText(nd6.M0(2131747359, null).toUpperCase());
        }
        b();
    }

    public final void b() {
        this.e = true;
        un2 un2Var = this.b;
        un2Var.d = co2.p(un2Var.e.p1, 255);
        un2Var.a();
        un2Var.invalidate();
        EditTextBoldCursor editTextBoldCursor = this.c;
        int selectionStart = editTextBoldCursor.getSelectionStart();
        int selectionEnd = editTextBoldCursor.getSelectionEnd();
        byte b = this.d;
        zn2 zn2Var = this.f;
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    editTextBoldCursor.setText(String.valueOf(Color.blue(zn2Var.p1)));
                }
            } else {
                editTextBoldCursor.setText(String.valueOf(Color.green(zn2Var.p1)));
            }
        } else {
            editTextBoldCursor.setText(String.valueOf(Color.red(zn2Var.p1)));
        }
        editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        this.e = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(52.0f), 1073741824));
    }
}
