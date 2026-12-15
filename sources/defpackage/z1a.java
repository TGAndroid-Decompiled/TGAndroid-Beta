package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.SaveToGallerySettingsActivity;
public final class z1a extends oa {
    public final SaveToGallerySettingsActivity d;

    public z1a(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        int i = bh9Var.f;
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
        return ((a2a) this.d.s.get(i)).a;
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        String str;
        View view = bh9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        boolean z = false;
        if (((a2a) arrayList.get(i)).a == 1) {
            pub pubVar = (pub) view;
            if (saveToGallerySettingsActivity.w.size() > 0) {
                z = true;
            }
            pubVar.setNeedDivider(z);
        } else if (((a2a) arrayList.get(i)).a == 6) {
            tub tubVar = (tub) view;
            d2a d0 = saveToGallerySettingsActivity.d0();
            if (i == saveToGallerySettingsActivity.e) {
                tubVar.f(fi6.M0(2131745560, null), d0.a, true);
                int i2 = vxb.Uj;
                tubVar.c(saveToGallerySettingsActivity.getThemedColor(i2), 2131232148);
                saveToGallerySettingsActivity.c0(tubVar, i2);
                return;
            }
            tubVar.f(fi6.M0(2131745553, null), d0.b, false);
            int i3 = vxb.Rj;
            tubVar.c(saveToGallerySettingsActivity.getThemedColor(i3), 2131232151);
            saveToGallerySettingsActivity.c0(tubVar, i3);
        } else if (((a2a) arrayList.get(i)).a == 7) {
            fvb fvbVar = (fvb) view;
            if (i == saveToGallerySettingsActivity.h) {
                long j = saveToGallerySettingsActivity.d0().c;
                if (saveToGallerySettingsActivity.c != null) {
                    fvbVar.setText(fi6.a0("SaveToGalleryVideoHintCurrent", null, 2131745556, new Object[0]));
                    return;
                }
                int i4 = saveToGallerySettingsActivity.a;
                if (i4 == 1) {
                    fvbVar.setText(fi6.a0("SaveToGalleryVideoHintUser", null, 2131745554, new Object[0]));
                    return;
                } else if (i4 == 4) {
                    fvbVar.setText(fi6.a0("SaveToGalleryVideoHintChannels", null, 2131745557, new Object[0]));
                    return;
                } else if (i4 == 2) {
                    fvbVar.setText(fi6.a0("SaveToGalleryVideoHintGroup", null, 2131745555, new Object[0]));
                    return;
                } else {
                    return;
                }
            }
            fvbVar.setText(((a2a) arrayList.get(i)).d);
        } else if (((a2a) arrayList.get(i)).a == 5) {
            ((tl5) view).setText(((a2a) arrayList.get(i)).d);
        } else if (((a2a) arrayList.get(i)).a == 2) {
            tkc tkcVar = (tkc) view;
            c2a c2aVar = ((a2a) arrayList.get(i)).c;
            TLObject b2 = saveToGallerySettingsActivity.getMessagesController().b2(c2aVar.d);
            if (b2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) b2;
                if (user.self) {
                    str = fi6.M0(2131745541, null);
                } else {
                    str = by2.m(0, user.first_name, user.last_name);
                }
            } else if (b2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) b2).title;
            } else {
                str = null;
            }
            tkcVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (c2aVar.a()) {
                if (c2aVar.a) {
                    sb.append(fi6.M0(2131745560, null));
                }
                if (c2aVar.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = c2aVar.c;
                    if (j2 > 0 && j2 < 4194304000L) {
                        sb.append(fi6.a0("SaveToGalleryVideosUpTo", null, 2131745552, bm.j0(j2, true, false)));
                    } else {
                        sb.append(fi6.a0("SaveToGalleryVideos", null, 2131745553, new Object[0]));
                    }
                }
            } else {
                sb.append(fi6.M0(2131745561, null));
            }
            if (i == arrayList.size() - 1 || ((a2a) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            tkcVar.d(b2, str, sb, z);
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        float f;
        TLObject M0;
        skc skcVar;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view = null;
        switch (i) {
            case 1:
                pub pubVar = new pub(viewGroup.getContext());
                pubVar.o(2131232109, fi6.M0(2131747565, null), true);
                pubVar.g(vxb.p6, vxb.o6);
                xyb.h(vxb.X5, null, pubVar);
                view = pubVar;
                break;
            case 2:
                View tkcVar = new tkc(4, 0, null, viewGroup.getContext(), false, false);
                xyb.h(vxb.X5, null, tkcVar);
                linearLayout = tkcVar;
                view = linearLayout;
                break;
            case 3:
                skcVar = new wla(viewGroup.getContext(), (ms9) null);
                view = skcVar;
                break;
            case 4:
                pub pubVar2 = new pub(viewGroup.getContext());
                pubVar2.k(fi6.M0(2131747557, null), false);
                pubVar2.g(-1, vxb.j7);
                xyb.h(vxb.X5, null, pubVar2);
                skcVar = pubVar2;
                view = skcVar;
                break;
            case 5:
                View tl5Var = new tl5(viewGroup.getContext());
                xyb.h(vxb.X5, null, tl5Var);
                skcVar = tl5Var;
                view = skcVar;
                break;
            case 6:
                View tubVar = new tub(viewGroup.getContext());
                xyb.h(vxb.X5, null, tubVar);
                skcVar = tubVar;
                view = skcVar;
                break;
            case 7:
                view = new fvb(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout2 = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout2.setOrientation(1);
                p7a p7aVar = new p7a(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                b2a b2aVar = new b2a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                b2aVar.setTextSize(bm.M(13.0f));
                b2aVar.setText(bm.j0(524288L, true, false));
                frameLayout.addView(b2aVar, x2f.e(-2, -2, 83));
                b2a b2aVar2 = new b2a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                b2aVar2.setTextSize(bm.M(13.0f));
                frameLayout.addView(b2aVar2, x2f.e(-2, -2, 81));
                b2a b2aVar3 = new b2a(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                b2aVar3.setTextSize(bm.M(13.0f));
                b2aVar3.setText(bm.j0(4194304000L, true, false));
                frameLayout.addView(b2aVar3, x2f.e(-2, -2, 85));
                linearLayout2.addView(frameLayout, x2f.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout2.addView(p7aVar, x2f.t(-1, 38, 0, 5, 0, 5, 4));
                long j = saveToGallerySettingsActivity.d0().c;
                if (j < 0 || j > 4194304000L) {
                    j = 4194304000L;
                }
                p7aVar.setReportChanges(true);
                p7aVar.setDelegate(new mo2(this, p7aVar, b2aVar, b2aVar2, b2aVar3));
                if (((float) j) > 7.340032E7f) {
                    f = o40.B((float) (j - 104857600), 4.0894464E9f, 0.3f, 0.7f);
                } else {
                    f = (((float) (j - 524288)) / 1.0433331E8f) * 0.7f;
                }
                p7aVar.setProgress(f);
                p7aVar.y.k(false, p7aVar.getProgress());
                xyb.h(vxb.X5, null, linearLayout2);
                linearLayout = linearLayout2;
                view = linearLayout;
                break;
            case 9:
                skc skcVar2 = new skc(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (ri3.D(saveToGallerySettingsActivity.b)) {
                    M0 = ij7.s1(SaveToGallerySettingsActivity.a0(saveToGallerySettingsActivity)).X1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    M0 = ij7.s1(SaveToGallerySettingsActivity.b0(saveToGallerySettingsActivity)).M0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                skcVar2.a(null, M0);
                xyb.h(vxb.X5, saveToGallerySettingsActivity.getResourceProvider(), skcVar2);
                skcVar = skcVar2;
                view = skcVar;
                break;
            case 10:
                skcVar = new wla(viewGroup.getContext(), (ms9) null);
                view = skcVar;
                break;
        }
        return a37.h(view, view, -1, -2);
    }
}
