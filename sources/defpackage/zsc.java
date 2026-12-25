package defpackage;

import android.view.View;
import org.telegram.ui.Components.UndoView;
public final class zsc implements View.OnClickListener {
    public final byte a;
    public final UndoView b;

    public zsc(UndoView undoView, byte b) {
        this.a = b;
        this.b = undoView;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        UndoView undoView = this.b;
        switch (b) {
            case 0:
                int i = UndoView.m0;
                if (undoView.a()) {
                    undoView.d(1, false);
                    return;
                }
                return;
            default:
                int i2 = UndoView.m0;
                undoView.d(1, false);
                return;
        }
    }
}
