package org.telegram.ui.Components;

import android.content.Context;
import org.telegram.ui.Components.ThemeEditorView;
public final class v extends bi9 {
    public final ThemeEditorView.EditorAlert f3;

    public v(ThemeEditorView.EditorAlert editorAlert, Context context) {
        super(context, null);
        this.f3 = editorAlert;
    }

    @Override
    public final boolean L0(float f) {
        if (f >= bm.M(48.0f) + this.f3.u1 + bm.m) {
            return true;
        }
        return false;
    }
}
