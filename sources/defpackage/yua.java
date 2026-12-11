package defpackage;

import android.content.Context;
import android.view.View;
public final class yua extends View {
    public final byte a;
    public final bva b;

    public yua(bva bvaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = bvaVar;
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
    public final void onDraw(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yua.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void setVisibility(int i) {
        switch (this.a) {
            case 0:
                super.setVisibility(i);
                zua zuaVar = this.b.N;
                if (zuaVar != null) {
                    zuaVar.b();
                    return;
                }
                return;
            default:
                super.setVisibility(i);
                return;
        }
    }
}
