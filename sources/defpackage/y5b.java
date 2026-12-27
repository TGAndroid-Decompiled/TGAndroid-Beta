package defpackage;

import android.content.Context;
import android.view.View;
public final class y5b extends View {
    public final byte a;
    public final b6b b;

    public y5b(b6b b6bVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = b6bVar;
    }

    @Override
    public final void invalidate() {
        switch (this.a) {
            case 0:
                super.invalidate();
                this.b.L();
                return;
            default:
                super.invalidate();
                return;
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y5b.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 0:
                super.setVisibility(i);
                z5b z5bVar = this.b.Q;
                if (z5bVar != null) {
                    z5bVar.b();
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
