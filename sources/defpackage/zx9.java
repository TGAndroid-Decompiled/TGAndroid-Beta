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
public final class zx9 extends ka {
    public final SaveToGallerySettingsActivity d;

    public zx9(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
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
        return ((ay9) this.d.s.get(i)).a;
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        String str;
        View view = zc9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        boolean z = false;
        if (((ay9) arrayList.get(i)).a == 1) {
            xpb xpbVar = (xpb) view;
            if (saveToGallerySettingsActivity.w.size() > 0) {
                z = true;
            }
            xpbVar.setNeedDivider(z);
        } else if (((ay9) arrayList.get(i)).a == 6) {
            bqb bqbVar = (bqb) view;
            dy9 c0 = saveToGallerySettingsActivity.c0();
            if (i == saveToGallerySettingsActivity.e) {
                bqbVar.f(ue6.M0(2131745638, null), c0.a, true);
                int i2 = etb.ck;
                bqbVar.c(saveToGallerySettingsActivity.getThemedColor(i2), 2131232146);
                saveToGallerySettingsActivity.b0(bqbVar, i2);
                return;
            }
            bqbVar.f(ue6.M0(2131745631, null), c0.b, false);
            int i3 = etb.Zj;
            bqbVar.c(saveToGallerySettingsActivity.getThemedColor(i3), 2131232149);
            saveToGallerySettingsActivity.b0(bqbVar, i3);
        } else if (((ay9) arrayList.get(i)).a == 7) {
            nqb nqbVar = (nqb) view;
            if (i == saveToGallerySettingsActivity.h) {
                long j = saveToGallerySettingsActivity.c0().c;
                if (saveToGallerySettingsActivity.c != null) {
                    nqbVar.setText(ue6.a0("SaveToGalleryVideoHintCurrent", null, 2131745634, new Object[0]));
                    return;
                }
                int i4 = saveToGallerySettingsActivity.a;
                if (i4 == 1) {
                    nqbVar.setText(ue6.a0("SaveToGalleryVideoHintUser", null, 2131745632, new Object[0]));
                    return;
                } else if (i4 == 4) {
                    nqbVar.setText(ue6.a0("SaveToGalleryVideoHintChannels", null, 2131745635, new Object[0]));
                    return;
                } else if (i4 == 2) {
                    nqbVar.setText(ue6.a0("SaveToGalleryVideoHintGroup", null, 2131745633, new Object[0]));
                    return;
                } else {
                    return;
                }
            }
            nqbVar.setText(((ay9) arrayList.get(i)).d);
        } else if (((ay9) arrayList.get(i)).a == 5) {
            ((li5) view).setText(((ay9) arrayList.get(i)).d);
        } else if (((ay9) arrayList.get(i)).a == 2) {
            agc agcVar = (agc) view;
            cy9 cy9Var = ((ay9) arrayList.get(i)).c;
            TLObject b2 = saveToGallerySettingsActivity.getMessagesController().b2(cy9Var.d);
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    str = ue6.M0(2131745619, null);
                } else {
                    str = pw2.m(0, user.first_name, user.last_name);
                }
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            } else {
                str = null;
            }
            agcVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (cy9Var.a()) {
                if (cy9Var.a) {
                    sb.append(ue6.M0(2131745638, null));
                }
                if (cy9Var.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = cy9Var.c;
                    if (j2 > 0 && j2 < 4194304000L) {
                        sb.append(ue6.a0("SaveToGalleryVideosUpTo", null, 2131745630, gl.j0(j2, true, false)));
                    } else {
                        sb.append(ue6.a0("SaveToGalleryVideos", null, 2131745631, new Object[0]));
                    }
                }
            } else {
                sb.append(ue6.M0(2131745639, null));
            }
            if (i == arrayList.size() - 1 || ((ay9) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            agcVar.d(b2, str, sb, z);
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        float f;
        int i2;
        TLObject M0;
        int i3;
        zfc zfcVar;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view = null;
        switch (i) {
            case 1:
                xpb xpbVar = new xpb(viewGroup.getContext());
                xpbVar.o(2131232107, ue6.M0(2131747640, null), true);
                xpbVar.g(etb.v6, etb.u6);
                cub.h(etb.d6, null, xpbVar);
                view = xpbVar;
                break;
            case 2:
                View agcVar = new agc(4, 0, null, viewGroup.getContext(), false, false);
                cub.h(etb.d6, null, agcVar);
                linearLayout = agcVar;
                view = linearLayout;
                break;
            case 3:
                zfcVar = new pha(viewGroup.getContext(), (nm9) null);
                view = zfcVar;
                break;
            case 4:
                xpb xpbVar2 = new xpb(viewGroup.getContext());
                xpbVar2.k(ue6.M0(2131747632, null), false);
                xpbVar2.g(-1, etb.p7);
                cub.h(etb.d6, null, xpbVar2);
                zfcVar = xpbVar2;
                view = zfcVar;
                break;
            case 5:
                View li5Var = new li5(viewGroup.getContext());
                cub.h(etb.d6, null, li5Var);
                zfcVar = li5Var;
                view = zfcVar;
                break;
            case 6:
                View bqbVar = new bqb(viewGroup.getContext());
                cub.h(etb.d6, null, bqbVar);
                zfcVar = bqbVar;
                view = zfcVar;
                break;
            case 7:
                view = new nqb(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout2 = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout2.setOrientation(1);
                p3a p3aVar = new p3a(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                by9 by9Var = new by9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                by9Var.setTextSize(gl.M(13.0f));
                by9Var.setText(gl.j0(524288L, true, false));
                frameLayout.addView(by9Var, vxe.e(-2, -2, 83));
                by9 by9Var2 = new by9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                by9Var2.setTextSize(gl.M(13.0f));
                frameLayout.addView(by9Var2, vxe.e(-2, -2, 81));
                by9 by9Var3 = new by9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                by9Var3.setTextSize(gl.M(13.0f));
                by9Var3.setText(gl.j0(4194304000L, true, false));
                frameLayout.addView(by9Var3, vxe.e(-2, -2, 85));
                linearLayout2.addView(frameLayout, vxe.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout2.addView(p3aVar, vxe.t(-1, 38, 0, 5, 0, 5, 4));
                long j = saveToGallerySettingsActivity.c0().c;
                if (j < 0 || j > 4194304000L) {
                    j = 4194304000L;
                }
                p3aVar.setReportChanges(true);
                p3aVar.setDelegate(new dn2(this, p3aVar, by9Var, by9Var2, by9Var3));
                if (((float) j) > 7.340032E7f) {
                    f = m00.B((float) (j - 104857600), 4.0894464E9f, 0.3f, 0.7f);
                } else {
                    f = (((float) (j - 524288)) / 1.0433331E8f) * 0.7f;
                }
                p3aVar.setProgress(f);
                p3aVar.y.n(false, p3aVar.getProgress());
                cub.h(etb.d6, null, linearLayout2);
                linearLayout = linearLayout2;
                view = linearLayout;
                break;
            case 9:
                zfc zfcVar2 = new zfc(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (bh3.D(saveToGallerySettingsActivity.b)) {
                    i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = fg7.s1(i3).X1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                    M0 = fg7.s1(i2).M0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                zfcVar2.a(null, M0);
                cub.h(etb.d6, saveToGallerySettingsActivity.getResourceProvider(), zfcVar2);
                zfcVar = zfcVar2;
                view = zfcVar;
                break;
            case 10:
                zfcVar = new pha(viewGroup.getContext(), (nm9) null);
                view = zfcVar;
                break;
        }
        return rw6.h(view, view, -1, -2);
    }
}
