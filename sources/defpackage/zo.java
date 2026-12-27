package defpackage;
public final class zo implements Runnable {
    public final byte a;
    public final ip b;

    public zo(ip ipVar, byte b) {
        this.a = b;
        this.b = ipVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ip ipVar = this.b;
        switch (b) {
            case 0:
                CharSequence charSequence = ipVar.f;
                if (charSequence != null) {
                    ipVar.c(charSequence, ipVar.h, true);
                    ipVar.f = null;
                    ipVar.h = false;
                    return;
                }
                return;
            default:
                ipVar.requestLayout();
                return;
        }
    }
}
