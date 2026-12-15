package defpackage;

import android.content.Context;
import android.view.View;
public final class vz implements View.OnClickListener {
    public final byte a;
    public final Context b;
    public final yxb c;

    public vz(Context context, yxb yxbVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = yxbVar;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new z8b(this.b, this.c).show();
                return;
            case 1:
                new z8b(this.b, this.c).show();
                return;
            case 2:
                new z8b(this.b, this.c).show();
                return;
            default:
                new z8b(this.b, this.c).show();
                return;
        }
    }
}
