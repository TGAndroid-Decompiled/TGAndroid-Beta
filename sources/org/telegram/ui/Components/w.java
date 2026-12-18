package org.telegram.ui.Components;

import android.content.Context;
import org.telegram.ui.Components.ThemeEditorView;
public final class w extends bn9 {
    public final ThemeEditorView.EditorAlert j3;

    public w(ThemeEditorView.EditorAlert editorAlert, Context context) {
        super(context, null);
        this.j3 = editorAlert;
    }

    @Override
    public final boolean K0(float f) {
        if (f >= cm.M(48.0f) + this.j3.x1 + cm.m) {
            return true;
        }
        return false;
    }
}
