package org.telegram.ui.Components;

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.Components.ThemeEditorView;
public final class g0 extends EditTextBoldCursor {
    public final i0 Q1;

    public g0(i0 i0Var, Context context) {
        super(context);
        this.Q1 = i0Var;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        float rawX = obtain.getRawX();
        float rawY = obtain.getRawY();
        ThemeEditorView.EditorAlert editorAlert = this.Q1.c;
        int i = ThemeEditorView.EditorAlert.F1;
        obtain.setLocation(rawX, rawY - editorAlert.b.getTranslationY());
        editorAlert.l1.dispatchTouchEvent(obtain);
        obtain.recycle();
        return super.dispatchTouchEvent(motionEvent);
    }
}
