package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ys extends be9 {
    public final Context c;
    public final zs d;

    public ys(zs zsVar, Context context) {
        this.d = zsVar;
        this.c = context;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (ef9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.H;
    }

    @Override
    public final int d(int i) {
        zs zsVar = this.d;
        if (i < zsVar.y || i >= zsVar.E) {
            if (i == zsVar.F) {
                return 1;
            }
            if (i != zsVar.G && i != zsVar.x) {
                return 0;
            }
            return 2;
        }
        return 0;
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        int i2;
        boolean z;
        int i3;
        View view = ef9Var.a;
        zs zsVar = this.d;
        ArrayList arrayList = zsVar.h;
        if (d(i) == 0) {
            int i4 = i - zsVar.y;
            ws wsVar = (ws) view;
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i4);
            boolean z2 = true;
            if (i4 != arrayList.size() - 1) {
                z = true;
            } else {
                z = false;
            }
            wsVar.b(stickerSetCovered, z);
            u29 u29Var = wsVar.f;
            i3 = ((e) zsVar).currentAccount;
            boolean D0 = yw6.d0(i3).D0(stickerSetCovered.set.id, true);
            wsVar.a(D0, false, false);
            qm6 qm6Var = zsVar.a;
            if (D0) {
                qm6Var.l(stickerSetCovered.set.id);
                if (u29Var != null) {
                    u29Var.a(false, false);
                }
            } else {
                if (qm6Var.h(stickerSetCovered.set.id) < 0) {
                    z2 = false;
                }
                if (u29Var != null) {
                    u29Var.a(z2, false);
                }
            }
            wsVar.setOnCheckedChangeListener(new o(this, stickerSetCovered, (byte) 13));
        } else if (d(i) == 2) {
            atb atbVar = (atb) view;
            if (i == zsVar.x) {
                atbVar.setTopPadding(17);
                atbVar.setBottomPadding(10);
                if (zsVar.I == 5) {
                    i2 = 2131754120;
                } else {
                    i2 = 2131754109;
                }
                atbVar.setText(fg6.M0(i2, null));
                return;
            }
            atbVar.setTopPadding(10);
            atbVar.setBottomPadding(17);
            atbVar.setText(null);
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        Context context = this.c;
        View view = null;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    view = new atb(context);
                }
            } else {
                view = new kf6(context);
            }
        } else {
            ws wsVar = new ws(context, true);
            qwb.h(svb.d6, null, wsVar);
            view = wsVar;
        }
        view.setLayoutParams(new qe9(-1, -2));
        return new ef9(view);
    }
}
