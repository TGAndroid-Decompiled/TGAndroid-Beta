package org.telegram.ui.Components;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.ViewPropertyAnimator;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ThemeEditorView;
public final class g0 implements TextWatcher {
    public final h0 a;

    public g0(h0 h0Var) {
        this.a = h0Var;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        boolean z;
        boolean z2;
        float f;
        if (this.a.b.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        float f2 = 0.0f;
        if (this.a.a.getAlpha() != 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z != z2) {
            ViewPropertyAnimator animate = this.a.a.animate();
            float f3 = 1.0f;
            if (z) {
                f2 = 1.0f;
            }
            ViewPropertyAnimator duration = animate.alpha(f2).setDuration(150L);
            if (z) {
                f = 1.0f;
            } else {
                f = 0.1f;
            }
            ViewPropertyAnimator scaleX = duration.scaleX(f);
            if (!z) {
                f3 = 0.1f;
            }
            scaleX.scaleY(f3).start();
        }
        String obj = this.a.b.getText().toString();
        int length = obj.length();
        ThemeEditorView.EditorAlert editorAlert = this.a.c;
        if (length != 0) {
            j44 j44Var = editorAlert.k1;
            if (j44Var != null) {
                j44Var.setText(ue6.M0(2131747885, null));
            }
        } else {
            cc9 adapter = editorAlert.i1.getAdapter();
            ThemeEditorView.EditorAlert editorAlert2 = this.a.c;
            if (adapter != editorAlert2.n1) {
                int y0 = editorAlert2.y0();
                this.a.c.k1.setText(ue6.M0(2131747948, null));
                this.a.c.k1.c();
                ThemeEditorView.EditorAlert editorAlert3 = this.a.c;
                editorAlert3.i1.setAdapter(editorAlert3.n1);
                this.a.c.n1.f();
                if (y0 > 0) {
                    this.a.c.m1.g1(0, -y0);
                }
            }
        }
        d0 d0Var = this.a.c.o1;
        if (d0Var != null && !obj.equals(d0Var.n)) {
            d0Var.n = obj;
            if (d0Var.h != null) {
                Utilities.g.a(d0Var.h);
                d0Var.h = null;
            }
            if (obj.length() == 0) {
                d0Var.e.clear();
                ThemeEditorView.EditorAlert editorAlert4 = d0Var.r;
                int i = ThemeEditorView.EditorAlert.C1;
                editorAlert4.v1 = editorAlert4.y0();
                d0Var.d = -1;
                d0Var.f();
                return;
            }
            int i2 = d0Var.d + 1;
            d0Var.d = i2;
            d0Var.h = new z39(d0Var, obj, i2, (byte) 25);
            Utilities.g.d(d0Var.h, 300L);
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
