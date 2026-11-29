package org.telegram.ui.Components;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import org.telegram.ui.Components.ThemeEditorView;
public final class t implements vyc {
    public final ThemeEditorView a;

    public t(ThemeEditorView themeEditorView) {
        this.a = themeEditorView;
    }

    @Override
    public final void a() {
        int i = 0;
        while (true) {
            ThemeEditorView themeEditorView = this.a;
            if (i < themeEditorView.e.size()) {
                csb csbVar = (csb) themeEditorView.e.get(i);
                int w0 = brb.w0(csbVar.i, csbVar.e, false);
                csbVar.h = w0;
                if (i == 0) {
                    themeEditorView.n.l1.c(w0);
                }
                i++;
            } else {
                ThemeEditorView.EditorAlert editorAlert = themeEditorView.n;
                int i2 = ThemeEditorView.EditorAlert.G1;
                editorAlert.G0(true);
                return;
            }
        }
    }

    @Override
    public final void b(File file, Bitmap bitmap, boolean z) {
        arb arbVar = this.a.o;
        brb.lm.delete(brb.Ee);
        brb.lm.delete(brb.Fe);
        brb.lm.delete(brb.Ge);
        brb.lm.delete(brb.He);
        brb.lm.delete(brb.Ie);
        brb.g0 = null;
        arbVar.v(null);
        if (bitmap != null) {
            brb.e0 = new BitmapDrawable(bitmap);
            brb.v1(arbVar, false, false, false);
            int[] q = hm.q(brb.e0);
            int i = q[0];
            brb.b0 = i;
            brb.W = i;
            int i2 = q[1];
            brb.c0 = i2;
            brb.a0 = i2;
            brb.h();
            brb.g(brb.d0);
            op7.e().k(op7.C4, new Object[0]);
            return;
        }
        brb.e0 = null;
        brb.d0 = null;
        brb.v1(arbVar, false, false, false);
        brb.s1(true);
    }
}
