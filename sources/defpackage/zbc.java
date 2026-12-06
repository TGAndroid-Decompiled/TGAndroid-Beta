package defpackage;
public final class zbc implements Runnable {
    public final byte a;
    public final tcc b;
    public final String c;
    public final k97 d;
    public final long e;
    public final int f;

    public zbc(tcc tccVar, String str, k97 k97Var, long j, int i, byte b) {
        this.a = b;
        this.b = tccVar;
        this.c = str;
        this.d = k97Var;
        this.e = j;
        this.f = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                tcc tccVar = this.b;
                k97 k97Var = this.d;
                long j = this.e;
                int i = this.f;
                e0f.b(str, new dcc(tccVar, k97Var, j, i), new dcc(tccVar, k97Var, j, i), false);
                return;
            default:
                if (str == null) {
                    str = "und";
                }
                k97 k97Var2 = this.d;
                k97Var2.k.originalLanguage = str;
                tcc tccVar2 = this.b;
                tccVar2.getMessagesStorage().a2(this.e, k97Var2.k);
                tccVar2.x.remove(Integer.valueOf(this.f));
                tccVar2.f(k97Var2);
                return;
        }
    }
}
