package defpackage;
public final class yn implements Runnable {
    public final byte a;
    public final io b;

    public yn(io ioVar, byte b) {
        this.a = b;
        this.b = ioVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        io ioVar = this.b;
        switch (b) {
            case 0:
                CharSequence charSequence = ioVar.f;
                if (charSequence != null) {
                    ioVar.c(charSequence, ioVar.h, true);
                    ioVar.f = null;
                    ioVar.h = false;
                    return;
                }
                return;
            default:
                ioVar.requestLayout();
                return;
        }
    }
}
