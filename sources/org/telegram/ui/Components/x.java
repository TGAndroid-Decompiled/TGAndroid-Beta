package org.telegram.ui.Components;

import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.ThemeEditorView;
public final class x extends lp9 {
    public final ThemeEditorView.EditorAlert a;

    public x(ThemeEditorView.EditorAlert editorAlert) {
        this.a = editorAlert;
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int i3 = ThemeEditorView.EditorAlert.F1;
        this.a.C0();
    }
}
