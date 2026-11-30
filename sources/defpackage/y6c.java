package defpackage;
public final class y6c implements Runnable {
    public final byte a;
    public final r7c b;
    public final String c;
    public final y57 d;
    public final long e;
    public final int f;

    public y6c(r7c r7cVar, String str, y57 y57Var, long j, int i, byte b) {
        this.a = b;
        this.b = r7cVar;
        this.c = str;
        this.d = y57Var;
        this.e = j;
        this.f = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                r7c r7cVar = this.b;
                y57 y57Var = this.d;
                long j = this.e;
                int i = this.f;
                ute.b(str, new c7c(r7cVar, y57Var, j, i), new c7c(r7cVar, y57Var, j, i), false);
                return;
            default:
                if (str == null) {
                    str = "und";
                }
                y57 y57Var2 = this.d;
                y57Var2.k.originalLanguage = str;
                r7c r7cVar2 = this.b;
                r7cVar2.getMessagesStorage().Z1(this.e, y57Var2.k);
                r7cVar2.w.remove(Integer.valueOf(this.f));
                r7cVar2.e(y57Var2);
                return;
        }
    }
}
