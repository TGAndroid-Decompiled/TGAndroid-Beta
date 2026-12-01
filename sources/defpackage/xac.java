package defpackage;

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class xac extends xo {
    public final fbc c;

    public xac(fbc fbcVar) {
        this.c = fbcVar;
    }

    @Override
    public final int i(int i) {
        fbc fbcVar = this.c;
        bc9 adapter = fbcVar.n.getAdapter();
        ebc ebcVar = fbcVar.s;
        if (adapter == ebcVar) {
            if ((ebcVar.d.get(i) instanceof Integer) || i >= ebcVar.x) {
                return ebcVar.w;
            }
            return 1;
        }
        aab aabVar = fbcVar.w;
        SparseArray sparseArray = aabVar.s;
        if (i != aabVar.E && (sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return 1;
        }
        return aabVar.e.a();
    }
}
