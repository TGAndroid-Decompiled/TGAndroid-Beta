package defpackage;
public final class zn implements Runnable {
    public final byte a;
    public final jo b;

    public zn(jo joVar, byte b) {
        this.a = b;
        this.b = joVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jo joVar = this.b;
        switch (b) {
            case 0:
                CharSequence charSequence = joVar.f;
                if (charSequence != null) {
                    joVar.c(charSequence, joVar.h, true);
                    joVar.f = null;
                    joVar.h = false;
                    return;
                }
                return;
            default:
                joVar.requestLayout();
                return;
        }
    }
}
