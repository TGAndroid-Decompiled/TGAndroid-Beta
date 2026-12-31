package defpackage;

import android.content.Context;
import android.view.View;
public final class zpa extends View {
    public final byte a;
    public final cqa b;

    public zpa(cqa cqaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = cqaVar;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zpa.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 0:
                super.setVisibility(i);
                aqa aqaVar = this.b.Q;
                if (aqaVar != null) {
                    aqaVar.b();
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
