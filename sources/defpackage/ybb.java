package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class ybb extends FrameLayout {
    public ya8 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final ehb e;

    public ybb(ehb ehbVar, Context context) {
        super(context);
        this.e = ehbVar;
    }

    public final void a(boolean z) {
        if (this.d != z) {
            this.d = z;
            invalidate();
            this.a.setIsVisible(z);
            this.e.A();
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (!this.d) {
            return;
        }
        super.dispatchDraw(canvas);
    }
}
