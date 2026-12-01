package defpackage;

import android.content.Context;
import android.view.View;
public final class wy implements View.OnClickListener {
    public final byte a;
    public final Context b;
    public final atb c;

    public wy(Context context, atb atbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = atbVar;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new d4b(this.b, this.c).show();
                return;
            case 1:
                new d4b(this.b, this.c).show();
                return;
            case 2:
                new d4b(this.b, this.c).show();
                return;
            default:
                new d4b(this.b, this.c).show();
                return;
        }
    }
}
