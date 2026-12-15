package defpackage;

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;
public final class x56 extends ve3 {
    public final LanguageSelectActivity F;

    public x56(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override
    public final void P(bh9 bh9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        ag9 ag9Var = languageSelectActivity.b;
        int i = ag9Var.D1;
        if (i != -1 && (view = ag9Var.E1) != null) {
            ag9Var.s1(i, view);
            ag9Var.invalidate();
        }
    }
}
