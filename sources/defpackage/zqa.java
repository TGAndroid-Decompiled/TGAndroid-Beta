package defpackage;
public final class zqa implements Runnable {
    public final byte a;
    public final ura b;

    public zqa(ura uraVar, byte b) {
        this.a = b;
        this.b = uraVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ura uraVar = this.b;
        switch (b) {
            case 0:
                uraVar.setVisibility(8);
                return;
            default:
                uraVar.setVisibility(8);
                return;
        }
    }
}
