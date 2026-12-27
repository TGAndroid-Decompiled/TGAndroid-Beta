package defpackage;
public final class web implements jhe {
    public final byte a = 0;
    public final boolean[] b;
    public final jhe c;
    public final qhe d;

    public web(qhe qheVar, boolean[] zArr, jhe jheVar) {
        this.d = qheVar;
        this.b = zArr;
        this.c = jheVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        String str = "failed";
        qhe qheVar = this.d;
        jhe jheVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (qheVar != null) {
                    qheVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                jheVar.a(str, l);
                return;
            default:
                zArr[0] = true;
                if (bool.booleanValue()) {
                    str = "paid";
                }
                jheVar.a(str, l);
                if (qheVar != null) {
                    qheVar.a(Boolean.TRUE);
                    return;
                }
                return;
        }
    }

    public web(boolean[] zArr, jhe jheVar, qhe qheVar) {
        this.b = zArr;
        this.c = jheVar;
        this.d = qheVar;
    }
}
