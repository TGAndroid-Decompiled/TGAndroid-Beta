package defpackage;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class vz9 extends ViewOutlineProvider {
    public final f0a a;

    public vz9(f0a f0aVar) {
        this.a = f0aVar;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (1.0f - this.a.U) * bm.M(12.0f));
    }
}
