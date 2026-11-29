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
            g44 g44Var = editorAlert.o1;
            if (g44Var != null) {
                g44Var.setText(nd6.M0(2131747866, null));
            }
        } else {
            aa9 adapter = editorAlert.m1.getAdapter();
            ThemeEditorView.EditorAlert editorAlert2 = this.a.c;
            if (adapter != editorAlert2.r1) {
                int E0 = editorAlert2.E0();
                this.a.c.o1.setText(nd6.M0(2131747929, null));
                this.a.c.o1.c();
                ThemeEditorView.EditorAlert editorAlert3 = this.a.c;
                editorAlert3.m1.setAdapter(editorAlert3.r1);
                this.a.c.r1.f();
                if (E0 > 0) {
                    this.a.c.q1.g1(0, -E0);
                }
            }
        }
        d0 d0Var = this.a.c.s1;
        if (d0Var != null && !obj.equals(d0Var.n)) {
            d0Var.n = obj;
            if (d0Var.h != null) {
                Utilities.g.a(d0Var.h);
                d0Var.h = null;
            }
            if (obj.length() == 0) {
                d0Var.e.clear();
                ThemeEditorView.EditorAlert editorAlert4 = d0Var.r;
                int i = ThemeEditorView.EditorAlert.G1;
                editorAlert4.z1 = editorAlert4.E0();
                d0Var.d = -1;
                d0Var.f();
                return;
            }
            int i2 = d0Var.d + 1;
            d0Var.d = i2;
            d0Var.h = new p59(d0Var, obj, i2, (byte) 24);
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
