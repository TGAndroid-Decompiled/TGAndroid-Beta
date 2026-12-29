package defpackage;
public final class wua implements ubf {
    public final yua a;
    public final ubf b;
    public final long c;
    public final boolean d;

    public wua(yua yuaVar, ubf ubfVar, long j, boolean z) {
        this.a = yuaVar;
        this.b = ubfVar;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void a(Object obj) {
        long j;
        rrc rrcVar;
        yua yuaVar = this.a;
        ubf ubfVar = this.b;
        long j2 = this.c;
        boolean z = this.d;
        int i = 2;
        if (!((Boolean) obj).booleanValue()) {
            yuaVar.l(2, ubfVar);
            return;
        }
        f7d f7dVar = yuaVar.c;
        if (!yuaVar.a && !yuaVar.p() && (f7dVar == null || ((rrcVar = f7dVar.prompt) != rrc.simBindPromptBind && rrcVar != rrc.simBindPromptPermission))) {
            yuaVar.l(0, ubfVar);
            return;
        }
        if (f7dVar != null && f7dVar.last_seq >= j2) {
            i = 1;
        } else if (!z) {
            StringBuilder o = nu8.o(j2, "verify: report ", " not taken, last_seq ");
            if (f7dVar != null) {
                j = f7dVar.last_seq;
            } else {
                j = 0;
            }
            o.append(j);
            yuaVar.v(o.toString());
            long d = yuaVar.d("recovery", true);
            if (d == 0) {
                yuaVar.l(2, ubfVar);
                return;
            }
            yuaVar.K = d;
            yuaVar.L = new wua(yuaVar, ubfVar, d, true);
            return;
        }
        yuaVar.l(i, ubfVar);
    }
}
