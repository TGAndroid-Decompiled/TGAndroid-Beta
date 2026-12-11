package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class zs extends na {
    public final at d;

    public zs(at atVar) {
        this.d = atVar;
    }

    @Override
    public final int b() {
        return this.d.h.size();
    }

    @Override
    public final int d(int i) {
        ArrayList arrayList = this.d.h;
        if (i >= 0 && i < arrayList.size()) {
            return ((ys) arrayList.get(i)).a;
        }
        return 0;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        boolean z2;
        if (i >= 0 && i < this.d.h.size()) {
            ys ysVar = (ys) this.d.h.get(i);
            int i2 = i + 1;
            int i3 = 0;
            if (i2 < this.d.h.size() && ((ys) this.d.h.get(i2)).a == ysVar.a) {
                z = true;
            } else {
                z = false;
            }
            int i4 = zf9Var.f;
            if (i4 == 0) {
                ((yk5) zf9Var.a).setText(ysVar.c);
            } else if (i4 == 2) {
                rtb rtbVar = (rtb) zf9Var.a;
                if (TextUtils.isEmpty(ysVar.c)) {
                    rtbVar.setFixedSize(12);
                    rtbVar.setText(null);
                    return;
                }
                rtbVar.setFixedSize(0);
                rtbVar.setText(ysVar.c);
            } else if (i4 == 1) {
                ftb ftbVar = (ftb) zf9Var.a;
                byte b = ysVar.d;
                if (b == 1) {
                    z2 = this.d.d.keep_archived_unmuted;
                    ftbVar.setCheckBoxIcon(0);
                } else if (b == 4) {
                    z2 = this.d.d.keep_archived_folders;
                    ftbVar.setCheckBoxIcon(0);
                } else if (b == 7) {
                    at atVar = this.d;
                    boolean z3 = atVar.d.archive_and_mute_new_noncontact_peers;
                    if (!atVar.getUserConfig().p() && !this.d.getMessagesController().n4.V0.f) {
                        i3 = 2131232539;
                    }
                    ftbVar.setCheckBoxIcon(i3);
                    z2 = z3;
                } else {
                    return;
                }
                ftbVar.f(ysVar.c, z2, z);
            }
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View rtbVar;
        at atVar = this.d;
        if (i == 0) {
            rtbVar = new yk5(atVar.getParentActivity());
        } else if (i == 1) {
            rtbVar = new ftb(atVar.getParentActivity());
        } else {
            rtbVar = new rtb(atVar.getParentActivity());
        }
        return new zf9(rtbVar);
    }
}
