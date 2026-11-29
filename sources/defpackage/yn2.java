package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class yn2 extends LinearLayout {
    public final xn2 a;
    public final xn2 b;
    public final xn2 c;
    public final EditTextBoldCursor d;
    public boolean e;
    public final zn2 f;

    public yn2(zn2 zn2Var, Context context) {
        super(context);
        this.f = zn2Var;
        setOrientation(1);
        setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
        xn2 xn2Var = new xn2(zn2Var, context);
        this.a = xn2Var;
        xn2Var.a(0);
        addView(xn2Var, dve.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        xn2 xn2Var2 = new xn2(zn2Var, context);
        this.b = xn2Var2;
        xn2Var2.a(1);
        addView(xn2Var2, dve.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        xn2 xn2Var3 = new xn2(zn2Var, context);
        this.c = xn2Var3;
        xn2Var3.a(2);
        addView(xn2Var3, dve.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(21);
        addView(linearLayout, dve.c(64.0f, -1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 16.0f);
        textView.setText(nd6.M0(2131747360, null).toUpperCase());
        textView.setTypeface(hm.o());
        linearLayout.addView(textView, dve.k(0.0f, 0.0f, 8.0f, 0.0f, -2, -2));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(brb.b0(hm.L(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(nd6.M0(2131751287, null), 6);
        editTextBoldCursor.setTypeface(hm.o());
        editTextBoldCursor.addTextChangedListener(new l28(this));
        editTextBoldCursor.setOnFocusChangeListener(new ut0(this, (byte) 3));
        editTextBoldCursor.setOnEditorActionListener(new mi((byte) 3));
        linearLayout.addView(editTextBoldCursor, dve.o(72, 36));
    }
}
