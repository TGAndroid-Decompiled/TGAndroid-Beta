package org.telegram.ui.Components;

import android.graphics.Color;
import android.text.Editable;
import android.text.TextWatcher;
public final class p implements TextWatcher {
    public final int a;
    public final q b;

    public p(q qVar, int i) {
        this.b = qVar;
        this.a = i;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        int i;
        int i2 = this.a;
        q qVar = this.b;
        EditTextBoldCursor[] editTextBoldCursorArr = qVar.I;
        if (qVar.r) {
            return;
        }
        qVar.r = true;
        int i3 = 0;
        while (i3 < editable.length()) {
            char charAt = editable.charAt(i3);
            if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'f') && (charAt < 'A' || charAt > 'F'))) {
                editable.replace(i3, i3 + 1, "");
                i3--;
            }
            i3++;
        }
        if (editable.length() == 0) {
            qVar.r = false;
            return;
        }
        try {
            i = Integer.parseInt(editTextBoldCursorArr[i2].getText().toString(), 16) | (-16777216);
        } catch (Exception unused) {
            i = -1;
        }
        qVar.setColorInner(i);
        int color = qVar.getColor();
        if (editable.length() == 6) {
            editable.replace(0, editable.length(), String.format("%02x%02x%02x", Byte.valueOf((byte) Color.red(color)), Byte.valueOf((byte) Color.green(color)), Byte.valueOf((byte) Color.blue(color))).toUpperCase());
            editTextBoldCursorArr[i2].setSelection(editable.length());
        }
        qVar.w[qVar.W].a(color);
        qVar.a.c(color, qVar.W, true);
        qVar.r = false;
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
