package defpackage;

import android.content.Context;
import android.view.View;
public final class wy implements View.OnClickListener {
    public final byte a;
    public final Context b;
    public final ysb c;

    public wy(Context context, ysb ysbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = ysbVar;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new c4b(this.b, this.c).show();
                return;
            case 1:
                new c4b(this.b, this.c).show();
                return;
            case 2:
                new c4b(this.b, this.c).show();
                return;
            default:
                new c4b(this.b, this.c).show();
                return;
        }
    }
}
