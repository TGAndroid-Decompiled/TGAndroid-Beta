package defpackage;

import android.content.Context;
import android.view.View;
public final class z00 implements View.OnClickListener {
    public final byte a;
    public final Context b;
    public final krd c;

    public z00(Context context, krd krdVar, byte b) {
        this.a = b;
        this.b = context;
        this.c = krdVar;
    }

    @Override
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                new mib(this.b, this.c).show();
                return;
            case 1:
                new mib(this.b, this.c).show();
                return;
            case 2:
                new mib(this.b, this.c).show();
                return;
            default:
                new mib(this.b, this.c).show();
                return;
        }
    }
}
