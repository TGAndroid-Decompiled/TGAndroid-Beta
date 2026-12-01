package org.telegram.ui.Components;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ThemeEditorView;
public final class w extends oc9 {
    public final ThemeEditorView.EditorAlert a;

    public w(ThemeEditorView.EditorAlert editorAlert) {
        this.a = editorAlert;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3 = ThemeEditorView.EditorAlert.C1;
        this.a.B0();
    }
}
