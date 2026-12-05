package defpackage;
public final class zza implements Runnable {
    public final byte a;
    public final d2b b;

    public zza(d2b d2bVar, byte b) {
        this.a = b;
        this.b = d2bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                d2bVar.V1();
                return;
            case 1:
                d2bVar.onBackPressed();
                return;
            default:
                new ai5(d2bVar.getContext()).show();
                return;
        }
    }
}
