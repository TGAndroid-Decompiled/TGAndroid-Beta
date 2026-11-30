package defpackage;

import android.content.Context;
import android.view.View;
public final class wcb extends mmc {
    public final byte a;
    public final Context b;
    public final udb c;

    public wcb(udb udbVar, Context context, byte b) {
        this.a = b;
        this.c = udbVar;
        this.b = context;
    }

    @Override
    public final void b(View view, int i, int i2) {
        switch (this.a) {
            case 0:
                ((pdb) view).b(i2);
                return;
            default:
                ((pdb) view).b(i2);
                return;
        }
    }

    @Override
    public final View d(int i) {
        byte b = this.a;
        Context context = this.b;
        udb udbVar = this.c;
        switch (b) {
            case 0:
                return new pdb(udbVar, context);
            default:
                return new pdb(udbVar, context);
        }
    }

    @Override
    public final int e() {
        switch (this.a) {
            case 0:
                return 2;
            default:
                return 1;
        }
    }

    @Override
    public final int h(int i) {
        switch (this.a) {
            case 0:
                if (i == 0) {
                    return 0;
                }
                return this.c.G1;
            default:
                return 5;
        }
    }
}
