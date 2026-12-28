package org.telegram.ui.Components;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.ViewPropertyAnimator;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ThemeEditorView;
public final class h0 implements TextWatcher {
    public final i0 a;

    public h0(i0 i0Var) {
        this.a = i0Var;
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
            g64 g64Var = editorAlert.n1;
            if (g64Var != null) {
                g64Var.setText(ki6.M0(2131747736, null));
            }
        } else {
            of9 adapter = editorAlert.l1.getAdapter();
            ThemeEditorView.EditorAlert editorAlert2 = this.a.c;
            if (adapter != editorAlert2.q1) {
                int z0 = editorAlert2.z0();
                this.a.c.n1.setText(ki6.M0(2131747799, null));
                this.a.c.n1.c();
                ThemeEditorView.EditorAlert editorAlert3 = this.a.c;
                editorAlert3.l1.setAdapter(editorAlert3.q1);
                this.a.c.q1.f();
                if (z0 > 0) {
                    this.a.c.p1.g1(0, -z0);
                }
            }
        }
        e0 e0Var = this.a.c.r1;
        if (e0Var != null && !obj.equals(e0Var.n)) {
            e0Var.n = obj;
            if (e0Var.h != null) {
                Utilities.g.a(e0Var.h);
                e0Var.h = null;
            }
            if (obj.length() == 0) {
                e0Var.e.clear();
                ThemeEditorView.EditorAlert editorAlert4 = e0Var.r;
                int i = ThemeEditorView.EditorAlert.F1;
                editorAlert4.y1 = editorAlert4.z0();
                e0Var.d = -1;
                e0Var.f();
                return;
            }
            int i2 = e0Var.d + 1;
            e0Var.d = i2;
            e0Var.h = new wz8(e0Var, obj, i2, (byte) 29);
            Utilities.g.c(e0Var.h, 300L);
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
