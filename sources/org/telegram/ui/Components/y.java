package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.ThemeEditorView;
public final class y extends AnimatorListenerAdapter {
    public final ThemeEditorView.EditorAlert a;

    public y(ThemeEditorView.EditorAlert editorAlert) {
        this.a = editorAlert;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ThemeEditorView.EditorAlert editorAlert = this.a;
        editorAlert.i1.setVisibility(4);
        editorAlert.l1.setVisibility(4);
        editorAlert.p1.setVisibility(4);
        editorAlert.x1 = false;
    }
}
