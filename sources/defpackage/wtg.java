package defpackage;
public final class wtg extends ssg {
    @Override
    public final void a(long j, Object obj) {
        ((ggg) ((mqg) s5h.l(j, obj))).a = false;
    }

    @Override
    public final void b(vog vogVar, vog vogVar2, long j) {
        mqg mqgVar = (mqg) s5h.l(j, vogVar);
        mqg mqgVar2 = (mqg) s5h.l(j, vogVar2);
        int size = mqgVar.size();
        int size2 = mqgVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((ggg) mqgVar).a) {
                mqgVar = mqgVar.i(size2 + size);
            }
            mqgVar.addAll(mqgVar2);
        }
        if (size > 0) {
            mqgVar2 = mqgVar;
        }
        s5h.d(j, vogVar, mqgVar2);
    }
}
