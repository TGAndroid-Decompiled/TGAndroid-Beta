package defpackage;

import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
public final class woc extends zp {
    public final epc c;

    public woc(epc epcVar) {
        this.c = epcVar;
    }

    @Override
    public final int i(int i) {
        epc epcVar = this.c;
        gn9 adapter = epcVar.n.getAdapter();
        dpc dpcVar = epcVar.s;
        if (adapter == dpcVar) {
            if ((dpcVar.d.get(i) instanceof Integer) || i >= dpcVar.x) {
                return dpcVar.w;
            }
            return 1;
        }
        smb smbVar = epcVar.w;
        SparseArray sparseArray = smbVar.s;
        if (i != smbVar.H && (sparseArray.get(i) == null || (sparseArray.get(i) instanceof TLRPC.Document))) {
            return 1;
        }
        return smbVar.e.a();
    }
}
