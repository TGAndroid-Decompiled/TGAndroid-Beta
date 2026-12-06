package defpackage;

import android.view.View;
import org.telegram.ui.LanguageSelectActivity;
public final class y36 extends ee3 {
    public final LanguageSelectActivity F;

    public y36(LanguageSelectActivity languageSelectActivity) {
        this.F = languageSelectActivity;
    }

    @Override
    public final void P(ef9 ef9Var) {
        View view;
        LanguageSelectActivity languageSelectActivity = this.F;
        languageSelectActivity.b.invalidate();
        ce9 ce9Var = languageSelectActivity.b;
        int i = ce9Var.D1;
        if (i != -1 && (view = ce9Var.E1) != null) {
            ce9Var.s1(i, view);
            ce9Var.invalidate();
        }
    }
}
