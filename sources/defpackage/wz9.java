package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class wz9 extends la {
    public final SaveToGallerySettingsActivity d;

    public wz9(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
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
        return ((xz9) this.d.s.get(i)).a;
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        String str;
        View view = ue9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        boolean z = false;
        if (((xz9) arrayList.get(i)).a == 1) {
            dsb dsbVar = (dsb) view;
            if (saveToGallerySettingsActivity.w.size() > 0) {
                z = true;
            }
            dsbVar.setNeedDivider(z);
        } else if (((xz9) arrayList.get(i)).a == 6) {
            hsb hsbVar = (hsb) view;
            a0a c0 = saveToGallerySettingsActivity.c0();
            if (i == saveToGallerySettingsActivity.e) {
                hsbVar.f(ag6.M0(2131745592, null), c0.a, true);
                int i2 = lvb.ck;
                hsbVar.c(saveToGallerySettingsActivity.getThemedColor(i2), 2131232146);
                saveToGallerySettingsActivity.b0(hsbVar, i2);
                return;
            }
            hsbVar.f(ag6.M0(2131745585, null), c0.b, false);
            int i3 = lvb.Zj;
            hsbVar.c(saveToGallerySettingsActivity.getThemedColor(i3), 2131232149);
            saveToGallerySettingsActivity.b0(hsbVar, i3);
        } else if (((xz9) arrayList.get(i)).a == 7) {
            tsb tsbVar = (tsb) view;
            if (i == saveToGallerySettingsActivity.h) {
                long j = saveToGallerySettingsActivity.c0().c;
                if (saveToGallerySettingsActivity.c != null) {
                    tsbVar.setText(ag6.a0("SaveToGalleryVideoHintCurrent", null, 2131745588, new Object[0]));
                    return;
                }
                int i4 = saveToGallerySettingsActivity.a;
                if (i4 == 1) {
                    tsbVar.setText(ag6.a0("SaveToGalleryVideoHintUser", null, 2131745586, new Object[0]));
                    return;
                } else if (i4 == 4) {
                    tsbVar.setText(ag6.a0("SaveToGalleryVideoHintChannels", null, 2131745589, new Object[0]));
                    return;
                } else if (i4 == 2) {
                    tsbVar.setText(ag6.a0("SaveToGalleryVideoHintGroup", null, 2131745587, new Object[0]));
                    return;
                } else {
                    return;
                }
            }
            tsbVar.setText(((xz9) arrayList.get(i)).d);
        } else if (((xz9) arrayList.get(i)).a == 5) {
            ((pj5) view).setText(((xz9) arrayList.get(i)).d);
        } else if (((xz9) arrayList.get(i)).a == 2) {
            kic kicVar = (kic) view;
            zz9 zz9Var = ((xz9) arrayList.get(i)).c;
            TLObject b2 = saveToGallerySettingsActivity.getMessagesController().b2(zz9Var.d);
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    str = ag6.M0(2131745573, null);
                } else {
                    str = ix2.m(0, user.first_name, user.last_name);
                }
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            } else {
                str = null;
            }
            kicVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (zz9Var.a()) {
                if (zz9Var.a) {
                    sb.append(ag6.M0(2131745592, null));
                }
                if (zz9Var.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = zz9Var.c;
                    if (j2 > 0 && j2 < 4194304000L) {
                        sb.append(ag6.a0("SaveToGalleryVideosUpTo", null, 2131745584, pl.j0(j2, true, false)));
                    } else {
                        sb.append(ag6.a0("SaveToGalleryVideos", null, 2131745585, new Object[0]));
                    }
                }
            } else {
                sb.append(ag6.M0(2131745593, null));
            }
            if (i == arrayList.size() - 1 || ((xz9) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            kicVar.d(b2, str, sb, z);
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        float f;
        TLObject M0;
        jic jicVar;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view = null;
        switch (i) {
            case 1:
                dsb dsbVar = new dsb(viewGroup.getContext());
                dsbVar.o(2131232107, ag6.M0(2131747597, null), true);
                dsbVar.g(lvb.v6, lvb.u6);
                jwb.h(lvb.d6, null, dsbVar);
                view = dsbVar;
                break;
            case 2:
                View kicVar = new kic(4, 0, null, viewGroup.getContext(), false, false);
                jwb.h(lvb.d6, null, kicVar);
                linearLayout = kicVar;
                view = linearLayout;
                break;
            case 3:
                jicVar = new mja(viewGroup.getContext(), (io9) null);
                view = jicVar;
                break;
            case 4:
                dsb dsbVar2 = new dsb(viewGroup.getContext());
                dsbVar2.k(ag6.M0(2131747589, null), false);
                dsbVar2.g(-1, lvb.p7);
                jwb.h(lvb.d6, null, dsbVar2);
                jicVar = dsbVar2;
                view = jicVar;
                break;
            case 5:
                View pj5Var = new pj5(viewGroup.getContext());
                jwb.h(lvb.d6, null, pj5Var);
                jicVar = pj5Var;
                view = jicVar;
                break;
            case 6:
                View hsbVar = new hsb(viewGroup.getContext());
                jwb.h(lvb.d6, null, hsbVar);
                jicVar = hsbVar;
                view = jicVar;
                break;
            case 7:
                view = new tsb(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout2 = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout2.setOrientation(1);
                n5a n5aVar = new n5a(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                yz9 yz9Var = new yz9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                yz9Var.setTextSize(pl.M(13.0f));
                yz9Var.setText(pl.j0(524288L, true, false));
                frameLayout.addView(yz9Var, j0f.e(-2, -2, 83));
                yz9 yz9Var2 = new yz9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                yz9Var2.setTextSize(pl.M(13.0f));
                frameLayout.addView(yz9Var2, j0f.e(-2, -2, 81));
                yz9 yz9Var3 = new yz9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                yz9Var3.setTextSize(pl.M(13.0f));
                yz9Var3.setText(pl.j0(4194304000L, true, false));
                frameLayout.addView(yz9Var3, j0f.e(-2, -2, 85));
                linearLayout2.addView(frameLayout, j0f.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout2.addView(n5aVar, j0f.t(-1, 38, 0, 5, 0, 5, 4));
                long j = saveToGallerySettingsActivity.c0().c;
                if (j < 0 || j > 4194304000L) {
                    j = 4194304000L;
                }
                n5aVar.setReportChanges(true);
                n5aVar.setDelegate(new rn2(this, n5aVar, yz9Var, yz9Var2, yz9Var3));
                if (((float) j) > 7.340032E7f) {
                    f = a10.B((float) (j - 104857600), 4.0894464E9f, 0.3f, 0.7f);
                } else {
                    f = (((float) (j - 524288)) / 1.0433331E8f) * 0.7f;
                }
                n5aVar.setProgress(f);
                n5aVar.y.n(false, n5aVar.getProgress());
                jwb.h(lvb.d6, null, linearLayout2);
                linearLayout = linearLayout2;
                view = linearLayout;
                break;
            case 9:
                jic jicVar2 = new jic(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (uh3.D(saveToGallerySettingsActivity.b)) {
                    M0 = kh7.s1(SaveToGallerySettingsActivity.Z(saveToGallerySettingsActivity)).X1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    M0 = kh7.s1(SaveToGallerySettingsActivity.a0(saveToGallerySettingsActivity)).M0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                jicVar2.a(null, M0);
                jwb.h(lvb.d6, saveToGallerySettingsActivity.getResourceProvider(), jicVar2);
                jicVar = jicVar2;
                view = jicVar;
                break;
            case 10:
                jicVar = new mja(viewGroup.getContext(), (io9) null);
                view = jicVar;
                break;
        }
        return wx6.h(view, view, -1, -2);
    }
}
