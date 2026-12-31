package defpackage;

import android.app.Activity;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class x28 extends wu1 {
    public final rjf je;
    public final g38 ke;

    public x28(g38 g38Var, rjf rjfVar) {
        super(null);
        this.ke = g38Var;
        this.je = rjfVar;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final void c(mfc mfcVar, int i, boolean z, int i2, long j) {
        Object obj;
        Object obj2;
        if (mfcVar instanceof xfc) {
            ?? tLObject = new TLObject();
            tLObject.geo = mfcVar.geo;
            obj2 = tLObject;
        } else if (mfcVar instanceof mgc) {
            mgc mgcVar = (mgc) mfcVar;
            long j2 = mgcVar.query_id;
            if (j2 != -1 && j2 != -2) {
                ?? tLObject2 = new TLObject();
                tLObject2.query_id = mgcVar.query_id;
                tLObject2.result_id = mgcVar.result_id;
                obj = tLObject2;
            } else {
                ?? tLObject3 = new TLObject();
                tLObject3.geo = mfcVar.geo;
                myb mybVar = mgcVar.geoAddress;
                tLObject3.address = mybVar;
                if (mybVar != null) {
                    tLObject3.flags |= 1;
                }
                Utilities.e.b(new dr7(mfcVar, tLObject3, (byte) 19));
                obj = tLObject3;
            }
            obj2 = obj;
        } else {
            return;
        }
        this.je.a(mfcVar, obj2);
    }

    @Override
    public final boolean g8() {
        return false;
    }

    @Override
    public final Activity getParentActivity() {
        return pm.X(this.ke.getContext());
    }

    @Override
    public final wue getResourceProvider() {
        return this.ke.m1;
    }

    @Override
    public final s8d h() {
        return zhf.h(this.currentAccount).f();
    }

    @Override
    public final boolean isLightStatusBar() {
        return false;
    }
}
