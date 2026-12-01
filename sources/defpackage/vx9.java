package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class vx9 extends ka {
    public final SaveToGallerySettingsActivity d;

    public vx9(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        int i = vc9Var.f;
        if (i == 1 || i == 2 || i == 4 || i == 6) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.d.s.size();
    }

    @Override
    public final int d(int i) {
        return ((wx9) this.d.s.get(i)).a;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        String str;
        View view = vc9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        boolean z = false;
        if (((wx9) arrayList.get(i)).a == 1) {
            spb spbVar = (spb) view;
            if (saveToGallerySettingsActivity.w.size() > 0) {
                z = true;
            }
            spbVar.setNeedDivider(z);
        } else if (((wx9) arrayList.get(i)).a == 6) {
            wpb wpbVar = (wpb) view;
            zx9 b0 = saveToGallerySettingsActivity.b0();
            if (i == saveToGallerySettingsActivity.e) {
                wpbVar.f(ue6.M0(2131745640, null), b0.a, true);
                int i2 = zsb.ck;
                wpbVar.c(saveToGallerySettingsActivity.getThemedColor(i2), 2131232146);
                saveToGallerySettingsActivity.a0(wpbVar, i2);
                return;
            }
            wpbVar.f(ue6.M0(2131745633, null), b0.b, false);
            int i3 = zsb.Zj;
            wpbVar.c(saveToGallerySettingsActivity.getThemedColor(i3), 2131232149);
            saveToGallerySettingsActivity.a0(wpbVar, i3);
        } else if (((wx9) arrayList.get(i)).a == 7) {
            iqb iqbVar = (iqb) view;
            if (i == saveToGallerySettingsActivity.h) {
                long j = saveToGallerySettingsActivity.b0().c;
                if (saveToGallerySettingsActivity.c != null) {
                    iqbVar.setText(ue6.a0("SaveToGalleryVideoHintCurrent", null, 2131745636, new Object[0]));
                    return;
                }
                int i4 = saveToGallerySettingsActivity.a;
                if (i4 == 1) {
                    iqbVar.setText(ue6.a0("SaveToGalleryVideoHintUser", null, 2131745634, new Object[0]));
                    return;
                } else if (i4 == 4) {
                    iqbVar.setText(ue6.a0("SaveToGalleryVideoHintChannels", null, 2131745637, new Object[0]));
                    return;
                } else if (i4 == 2) {
                    iqbVar.setText(ue6.a0("SaveToGalleryVideoHintGroup", null, 2131745635, new Object[0]));
                    return;
                } else {
                    return;
                }
            }
            iqbVar.setText(((wx9) arrayList.get(i)).d);
        } else if (((wx9) arrayList.get(i)).a == 5) {
            ((li5) view).setText(((wx9) arrayList.get(i)).d);
        } else if (((wx9) arrayList.get(i)).a == 2) {
            vfc vfcVar = (vfc) view;
            yx9 yx9Var = ((wx9) arrayList.get(i)).c;
            TLObject b2 = saveToGallerySettingsActivity.getMessagesController().b2(yx9Var.d);
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    str = ue6.M0(2131745621, null);
                } else {
                    str = pw2.m(0, user.first_name, user.last_name);
                }
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            } else {
                str = null;
            }
            vfcVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (yx9Var.a()) {
                if (yx9Var.a) {
                    sb.append(ue6.M0(2131745640, null));
                }
                if (yx9Var.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = yx9Var.c;
                    if (j2 > 0 && j2 < 4194304000L) {
                        sb.append(ue6.a0("SaveToGalleryVideosUpTo", null, 2131745632, gl.j0(j2, true, false)));
                    } else {
                        sb.append(ue6.a0("SaveToGalleryVideos", null, 2131745633, new Object[0]));
                    }
                }
            } else {
                sb.append(ue6.M0(2131745641, null));
            }
            if (i == arrayList.size() - 1 || ((wx9) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            vfcVar.d(b2, str, sb, z);
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        float f;
        int i2;
        TLObject M0;
        int i3;
        ufc ufcVar;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view = null;
        switch (i) {
            case 1:
                spb spbVar = new spb(viewGroup.getContext());
                spbVar.o(2131232107, ue6.M0(2131747642, null), true);
                spbVar.g(zsb.v6, zsb.u6);
                xtb.h(zsb.d6, null, spbVar);
                view = spbVar;
                break;
            case 2:
                View vfcVar = new vfc(4, 0, null, viewGroup.getContext(), false, false);
                xtb.h(zsb.d6, null, vfcVar);
                linearLayout = vfcVar;
                view = linearLayout;
                break;
            case 3:
                ufcVar = new lha(viewGroup.getContext(), (jm9) null);
                view = ufcVar;
                break;
            case 4:
                spb spbVar2 = new spb(viewGroup.getContext());
                spbVar2.k(ue6.M0(2131747634, null), false);
                spbVar2.g(-1, zsb.p7);
                xtb.h(zsb.d6, null, spbVar2);
                ufcVar = spbVar2;
                view = ufcVar;
                break;
            case 5:
                View li5Var = new li5(viewGroup.getContext());
                xtb.h(zsb.d6, null, li5Var);
                ufcVar = li5Var;
                view = ufcVar;
                break;
            case 6:
                View wpbVar = new wpb(viewGroup.getContext());
                xtb.h(zsb.d6, null, wpbVar);
                ufcVar = wpbVar;
                view = ufcVar;
                break;
            case 7:
                view = new iqb(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout2 = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout2.setOrientation(1);
                l3a l3aVar = new l3a(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                xx9 xx9Var = new xx9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                xx9Var.setTextSize(gl.M(13.0f));
                xx9Var.setText(gl.j0(524288L, true, false));
                frameLayout.addView(xx9Var, rxe.e(-2, -2, 83));
                xx9 xx9Var2 = new xx9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                xx9Var2.setTextSize(gl.M(13.0f));
                frameLayout.addView(xx9Var2, rxe.e(-2, -2, 81));
                xx9 xx9Var3 = new xx9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                xx9Var3.setTextSize(gl.M(13.0f));
                xx9Var3.setText(gl.j0(4194304000L, true, false));
                frameLayout.addView(xx9Var3, rxe.e(-2, -2, 85));
                linearLayout2.addView(frameLayout, rxe.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout2.addView(l3aVar, rxe.t(-1, 38, 0, 5, 0, 5, 4));
                long j = saveToGallerySettingsActivity.b0().c;
                if (j < 0 || j > 4194304000L) {
                    j = 4194304000L;
                }
                l3aVar.setReportChanges(true);
                l3aVar.setDelegate(new dn2(this, l3aVar, xx9Var, xx9Var2, xx9Var3));
                if (((float) j) > 7.340032E7f) {
                    f = m00.B((float) (j - 104857600), 4.0894464E9f, 0.3f, 0.7f);
                } else {
                    f = (((float) (j - 524288)) / 1.0433331E8f) * 0.7f;
                }
                l3aVar.setProgress(f);
                l3aVar.y.n(false, l3aVar.getProgress());
                xtb.h(zsb.d6, null, linearLayout2);
                linearLayout = linearLayout2;
                view = linearLayout;
                break;
            case 9:
                ufc ufcVar2 = new ufc(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (bh3.D(saveToGallerySettingsActivity.b)) {
                    i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = fg7.s1(i3).X1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = fg7.s1(i2).M0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                ufcVar2.a(null, M0);
                xtb.h(zsb.d6, saveToGallerySettingsActivity.getResourceProvider(), ufcVar2);
                ufcVar = ufcVar2;
                view = ufcVar;
                break;
            case 10:
                ufcVar = new lha(viewGroup.getContext(), (jm9) null);
                view = ufcVar;
                break;
        }
        return rw6.h(view, view, -1, -2);
    }
}
