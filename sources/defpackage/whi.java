package defpackage;
public final class whi extends yhi {
    @Override
    public final void a(long j, Object obj) {
        lfi lfiVar = (lfi) ((dhi) gji.g(obj, j));
        if (lfiVar.a) {
            lfiVar.a = false;
        }
    }

    @Override
    public final void b(long j, Object obj, Object obj2) {
        dhi dhiVar = (dhi) gji.g(obj, j);
        dhi dhiVar2 = (dhi) gji.g(obj2, j);
        int size = dhiVar.size();
        int size2 = dhiVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((lfi) dhiVar).a) {
                dhiVar = dhiVar.zzg(size2 + size);
            }
            dhiVar.addAll(dhiVar2);
        }
        if (size > 0) {
            dhiVar2 = dhiVar;
        }
        gji.i(obj, j, dhiVar2);
    }
}
