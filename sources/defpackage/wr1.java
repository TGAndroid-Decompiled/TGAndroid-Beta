package defpackage;

import android.content.Context;
import android.os.Bundle;
public final class wr1 extends wv1 {
    public final byte f;
    public boolean h;

    public wr1(Context context, wn5 wn5Var, Bundle bundle, byte b) {
        super(context, wn5Var, bundle);
        this.f = b;
    }

    @Override
    public final void a() {
        switch (this.f) {
            case 0:
                if (!this.h) {
                    this.h = true;
                    super.a();
                    return;
                }
                return;
            default:
                if (!this.h) {
                    this.h = true;
                    super.a();
                    return;
                }
                return;
        }
    }
}
