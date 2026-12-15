package defpackage;

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;
public final class z56 extends ve3 {
    public final LanguageSelectActivity F;

    public z56(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override
    public final void P(eh9 eh9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        dg9 dg9Var = languageSelectActivity.b;
        int i = dg9Var.D1;
        if (i != -1 && (view = dg9Var.E1) != null) {
            dg9Var.s1(i, view);
            dg9Var.invalidate();
        }
    }
}
