package defpackage;

import android.location.Location;
public final class w52 implements lv2 {
    public final byte a;
    public final c62 b;

    public w52(c62 c62Var, byte b) {
        this.a = b;
        this.b = c62Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        c62 c62Var = this.b;
        switch (b) {
            case 0:
                c62Var.h0((q45) obj);
                return;
            default:
                c62Var.o0((Location) obj);
                return;
        }
    }
}
