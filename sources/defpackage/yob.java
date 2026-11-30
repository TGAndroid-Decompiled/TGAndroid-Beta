package defpackage;

import android.content.Context;
public final class yob extends v86 {
    public final byte M;
    public final zob N;

    public yob(zob zobVar, Context context, trb trbVar, byte b) {
        super(context, trbVar);
        this.M = b;
        this.N = zobVar;
    }

    @Override
    public final int c() {
        byte b = this.M;
        zob zobVar = this.N;
        switch (b) {
            case 0:
                return zobVar.a(super.c());
            default:
                return zobVar.a(super.c());
        }
    }

    @Override
    public final int d(int i) {
        byte b = this.M;
        zob zobVar = this.N;
        switch (b) {
            case 0:
                return zobVar.a(i);
            default:
                return zobVar.a(i);
        }
    }
}
