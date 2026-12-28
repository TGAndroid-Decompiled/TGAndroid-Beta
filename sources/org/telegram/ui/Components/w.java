package org.telegram.ui.Components;

import android.content.Context;
import org.telegram.ui.Components.ThemeEditorView;
public final class w extends kf9 {
    public final ThemeEditorView.EditorAlert i3;

    public w(ThemeEditorView.EditorAlert editorAlert, Context context) {
        super(context, null);
        this.i3 = editorAlert;
    }

    @Override
    public final boolean L0(float f) {
        if (f >= nm.M(48.0f) + this.i3.x1 + nm.m) {
            return true;
        }
        return false;
    }
}
