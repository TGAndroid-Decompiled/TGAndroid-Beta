package org.telegram.ui.Components;

import android.content.Context;
import org.telegram.ui.Components.ThemeEditorView;
public final class v extends ye9 {
    public final ThemeEditorView.EditorAlert g3;

    public v(ThemeEditorView.EditorAlert editorAlert, Context context) {
        super(context, null);
        this.g3 = editorAlert;
    }

    @Override
    public final boolean J0(float f) {
        if (f >= am.M(48.0f) + this.g3.u1 + am.m) {
            return true;
        }
        return false;
    }
}
