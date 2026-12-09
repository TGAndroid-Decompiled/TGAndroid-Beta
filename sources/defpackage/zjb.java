package defpackage;
public final class zjb extends bkb {
    public final byte g;
    public final Object h;

    public zjb(Object obj, byte b) {
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void e() {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                my8 my8Var = (my8) obj;
                my8Var.R = false;
                my8Var.invalidate();
                return;
            case 1:
                ie8 w = ((zkb) obj).w();
                if (w != null) {
                    w.W(true);
                    return;
                }
                return;
            default:
                lf0 lf0Var = (lf0) obj;
                lf0Var.post(new n7b(lf0Var, (byte) 22));
                return;
        }
    }

    @Override
    public final void f(boolean z) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                my8 my8Var = (my8) obj;
                my8Var.R = true;
                my8Var.invalidate();
                return;
            case 1:
                ie8 w = ((zkb) obj).w();
                if (w != null) {
                    w.W(false);
                }
                od8 od8Var = this.f;
                if (od8Var != null) {
                    od8Var.setTranslationX(0.0f);
                    this.f.setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                ((lf0) obj).setVisibility(0);
                return;
        }
    }
}
