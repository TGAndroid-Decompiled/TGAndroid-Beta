package defpackage;
public final class yzb implements cqc {
    public final byte a;
    public final boolean b;
    public final String c;

    public yzb(boolean z, String str, byte b) {
        this.a = b;
        this.b = z;
        this.c = str;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        n0c n0cVar = null;
        j0c j0cVar = null;
        String str = this.c;
        boolean z = this.b;
        i9d i9dVar = (i9d) obj;
        switch (b) {
            case 0:
                if (i9dVar != null && z && p0c.vm.add(str)) {
                    o0c o0cVar = p0c.I;
                    if (o0cVar != null) {
                        n0cVar = o0cVar.i(false);
                    }
                    if (n0cVar != null && str.equals(n0cVar.o)) {
                        p0c.s1(true);
                        return;
                    }
                    return;
                }
                return;
            default:
                if (i9dVar != null && z && p0c.vm.add(str)) {
                    o0c o0cVar2 = p0c.I;
                    if (o0cVar2 != null) {
                        j0cVar = o0cVar2.j0;
                    }
                    if (j0cVar != null && str.equals(j0cVar.c)) {
                        p0c.s1(true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
