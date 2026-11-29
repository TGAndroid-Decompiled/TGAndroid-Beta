package defpackage;
public final class xvd extends tud {
    @Override
    public final void a(long j, Object obj) {
        ((fid) ((msd) v7e.l(j, obj))).a = false;
    }

    @Override
    public final void b(vqd vqdVar, vqd vqdVar2, long j) {
        msd msdVar = (msd) v7e.l(j, vqdVar);
        msd msdVar2 = (msd) v7e.l(j, vqdVar2);
        int size = msdVar.size();
        int size2 = msdVar2.size();
        if (size > 0 && size2 > 0) {
            if (!((fid) msdVar).a) {
                msdVar = msdVar.f(size2 + size);
            }
            msdVar.addAll(msdVar2);
        }
        if (size > 0) {
            msdVar2 = msdVar;
        }
        v7e.d(j, vqdVar, msdVar2);
    }
}
