package defpackage;

import android.content.Context;
import android.view.View;
public final class vz implements View.OnClickListener {
    public final byte a;
    public final Context b;
    public final ayb c;

    public vz(Context context, ayb aybVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = aybVar;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new a9b(this.b, this.c).show();
                return;
            case 1:
                new a9b(this.b, this.c).show();
                return;
            case 2:
                new a9b(this.b, this.c).show();
                return;
            default:
                new a9b(this.b, this.c).show();
                return;
        }
    }
}
