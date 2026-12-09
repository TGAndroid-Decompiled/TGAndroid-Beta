package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class zs extends oa {
    public final at d;

    public zs(at atVar) {
        this.d = atVar;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        if (i != 2 && i != 0) {
            return true;
        }
        return false;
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
    public final void t(ig9 ig9Var, int i) {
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
            int i4 = ig9Var.f;
            if (i4 == 0) {
                ((zk5) ig9Var.a).setText(ysVar.c);
            } else if (i4 == 2) {
                wtb wtbVar = (wtb) ig9Var.a;
                if (TextUtils.isEmpty(ysVar.c)) {
                    wtbVar.setFixedSize(12);
                    wtbVar.setText(null);
                    return;
                }
                wtbVar.setFixedSize(0);
                wtbVar.setText(ysVar.c);
            } else if (i4 == 1) {
                ktb ktbVar = (ktb) ig9Var.a;
                byte b = ysVar.d;
                if (b == 1) {
                    z2 = this.d.d.keep_archived_unmuted;
                    ktbVar.setCheckBoxIcon(0);
                } else if (b == 4) {
                    z2 = this.d.d.keep_archived_folders;
                    ktbVar.setCheckBoxIcon(0);
                } else if (b == 7) {
                    at atVar = this.d;
                    boolean z3 = atVar.d.archive_and_mute_new_noncontact_peers;
                    if (!atVar.getUserConfig().p() && !this.d.getMessagesController().n4.W0.f) {
                        i3 = 2131232539;
                    }
                    ktbVar.setCheckBoxIcon(i3);
                    z2 = z3;
                } else {
                    return;
                }
                ktbVar.f(ysVar.c, z2, z);
            }
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        View wtbVar;
        at atVar = this.d;
        if (i == 0) {
            wtbVar = new zk5(atVar.getParentActivity());
        } else if (i == 1) {
            wtbVar = new ktb(atVar.getParentActivity());
        } else {
            wtbVar = new wtb(atVar.getParentActivity());
        }
        return new ig9(wtbVar);
    }
}
