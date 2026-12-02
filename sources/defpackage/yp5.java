package defpackage;
public final class yp5 extends ym6 {
    public final byte g;
    public final String h;
    public final String i;

    public yp5(String str, String str2, byte b) {
        this.g = b;
        this.h = str;
        this.i = str2;
    }

    @Override
    public final void a(bxd bxdVar) {
        switch (this.g) {
            case 0:
                bxdVar.i(this);
                return;
            default:
                bxdVar.s(this);
                return;
        }
    }

    @Override
    public final String f() {
        byte b = this.g;
        String str = this.i;
        String str2 = this.h;
        switch (b) {
            case 0:
                return "destination=" + str2 + ", title=" + str;
            default:
                return "destination=" + str2 + ", title=" + str;
        }
    }
}
