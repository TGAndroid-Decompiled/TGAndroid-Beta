package defpackage;
public final class xac implements Runnable {
    public final byte a;
    public final fkc b;
    public final String c;

    public xac(fkc fkcVar, String str, byte b) {
        this.a = b;
        this.b = fkcVar;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                fkcVar.a(str, Boolean.FALSE);
                return;
            case 1:
                fkcVar.a(null, str);
                return;
            case 2:
                fkcVar.a(null, str);
                return;
            default:
                fkcVar.a(null, str);
                return;
        }
    }
}
