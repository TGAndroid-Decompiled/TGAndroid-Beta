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
public final class yv9 extends la {
    public final SaveToGallerySettingsActivity d;

    public yv9(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        int i = xa9Var.f;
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
        return ((zv9) this.d.s.get(i)).a;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        String str;
        View view = xa9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        boolean z = false;
        if (((zv9) arrayList.get(i)).a == 1) {
            tnb tnbVar = (tnb) view;
            if (saveToGallerySettingsActivity.w.size() > 0) {
                z = true;
            }
            tnbVar.setNeedDivider(z);
        } else if (((zv9) arrayList.get(i)).a == 6) {
            xnb xnbVar = (xnb) view;
            cw9 c0 = saveToGallerySettingsActivity.c0();
            if (i == saveToGallerySettingsActivity.e) {
                xnbVar.f(nd6.M0(2131745616, null), c0.a, true);
                int i2 = brb.ck;
                xnbVar.c(saveToGallerySettingsActivity.getThemedColor(i2), 2131232144);
                saveToGallerySettingsActivity.b0(xnbVar, i2);
                return;
            }
            xnbVar.f(nd6.M0(2131745609, null), c0.b, false);
            int i3 = brb.Zj;
            xnbVar.c(saveToGallerySettingsActivity.getThemedColor(i3), 2131232147);
            saveToGallerySettingsActivity.b0(xnbVar, i3);
        } else if (((zv9) arrayList.get(i)).a == 7) {
            job jobVar = (job) view;
            if (i == saveToGallerySettingsActivity.h) {
                long j = saveToGallerySettingsActivity.c0().c;
                if (saveToGallerySettingsActivity.c != null) {
                    jobVar.setText(nd6.a0("SaveToGalleryVideoHintCurrent", null, 2131745612, new Object[0]));
                    return;
                }
                int i4 = saveToGallerySettingsActivity.a;
                if (i4 == 1) {
                    jobVar.setText(nd6.a0("SaveToGalleryVideoHintUser", null, 2131745610, new Object[0]));
                    return;
                } else if (i4 == 4) {
                    jobVar.setText(nd6.a0("SaveToGalleryVideoHintChannels", null, 2131745613, new Object[0]));
                    return;
                } else if (i4 == 2) {
                    jobVar.setText(nd6.a0("SaveToGalleryVideoHintGroup", null, 2131745611, new Object[0]));
                    return;
                } else {
                    return;
                }
            }
            jobVar.setText(((zv9) arrayList.get(i)).d);
        } else if (((zv9) arrayList.get(i)).a == 5) {
            ((fh5) view).setText(((zv9) arrayList.get(i)).d);
        } else if (((zv9) arrayList.get(i)).a == 2) {
            xdc xdcVar = (xdc) view;
            bw9 bw9Var = ((zv9) arrayList.get(i)).c;
            TLObject c2 = saveToGallerySettingsActivity.getMessagesController().c2(bw9Var.d);
            if (c2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) c2;
                if (user.self) {
                    str = nd6.M0(2131745597, null);
                } else {
                    str = rw2.m(0, user.first_name, user.last_name);
                }
            } else if (c2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) c2).title;
            } else {
                str = null;
            }
            xdcVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (bw9Var.a()) {
                if (bw9Var.a) {
                    sb.append(nd6.M0(2131745616, null));
                }
                if (bw9Var.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = bw9Var.c;
                    if (j2 > 0 && j2 < 4194304000L) {
                        sb.append(nd6.a0("SaveToGalleryVideosUpTo", null, 2131745608, hm.i0(j2, true, false)));
                    } else {
                        sb.append(nd6.a0("SaveToGalleryVideos", null, 2131745609, new Object[0]));
                    }
                }
            } else {
                sb.append(nd6.M0(2131745617, null));
            }
            if (i == arrayList.size() - 1 || ((zv9) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            xdcVar.d(c2, str, sb, z);
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        LinearLayout linearLayout;
        float f;
        int i2;
        TLObject N0;
        int i3;
        wdc wdcVar;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view = null;
        switch (i) {
            case 1:
                tnb tnbVar = new tnb(viewGroup.getContext());
                tnbVar.o(2131232105, nd6.M0(2131747618, null), true);
                tnbVar.g(brb.v6, brb.u6);
                asb.h(brb.d6, null, tnbVar);
                view = tnbVar;
                break;
            case 2:
                View xdcVar = new xdc(4, 0, null, viewGroup.getContext(), false, false);
                asb.h(brb.d6, null, xdcVar);
                linearLayout = xdcVar;
                view = linearLayout;
                break;
            case 3:
                wdcVar = new kfa(viewGroup.getContext(), (mk9) null);
                view = wdcVar;
                break;
            case 4:
                tnb tnbVar2 = new tnb(viewGroup.getContext());
                tnbVar2.k(nd6.M0(2131747610, null), false);
                tnbVar2.g(-1, brb.p7);
                asb.h(brb.d6, null, tnbVar2);
                wdcVar = tnbVar2;
                view = wdcVar;
                break;
            case 5:
                View fh5Var = new fh5(viewGroup.getContext());
                asb.h(brb.d6, null, fh5Var);
                wdcVar = fh5Var;
                view = wdcVar;
                break;
            case 6:
                View xnbVar = new xnb(viewGroup.getContext());
                asb.h(brb.d6, null, xnbVar);
                wdcVar = xnbVar;
                view = wdcVar;
                break;
            case 7:
                view = new job(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout2 = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout2.setOrientation(1);
                n1a n1aVar = new n1a(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                aw9 aw9Var = new aw9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                aw9Var.setTextSize(hm.L(13.0f));
                aw9Var.setText(hm.i0(524288L, true, false));
                frameLayout.addView(aw9Var, dve.e(-2, -2, 83));
                aw9 aw9Var2 = new aw9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                aw9Var2.setTextSize(hm.L(13.0f));
                frameLayout.addView(aw9Var2, dve.e(-2, -2, 81));
                aw9 aw9Var3 = new aw9(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                aw9Var3.setTextSize(hm.L(13.0f));
                aw9Var3.setText(hm.i0(4194304000L, true, false));
                frameLayout.addView(aw9Var3, dve.e(-2, -2, 85));
                linearLayout2.addView(frameLayout, dve.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout2.addView(n1aVar, dve.t(-1, 38, 0, 5, 0, 5, 4));
                long j = saveToGallerySettingsActivity.c0().c;
                if (j < 0 || j > 4194304000L) {
                    j = 4194304000L;
                }
                n1aVar.setReportChanges(true);
                n1aVar.setDelegate(new hn2(this, n1aVar, aw9Var, aw9Var2, aw9Var3));
                if (((float) j) > 7.340032E7f) {
                    f = b10.B((float) (j - 104857600), 4.0894464E9f, 0.3f, 0.7f);
                } else {
                    f = (((float) (j - 524288)) / 1.0433331E8f) * 0.7f;
                }
                n1aVar.setProgress(f);
                n1aVar.y.o(false, n1aVar.getProgress());
                asb.h(brb.d6, null, linearLayout2);
                linearLayout = linearLayout2;
                view = linearLayout;
                break;
            case 9:
                wdc wdcVar2 = new wdc(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (fh3.D(saveToGallerySettingsActivity.b)) {
                    i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                    N0 = ye7.t1(i3).Y1(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                    N0 = ye7.t1(i2).N0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                wdcVar2.a(null, N0);
                asb.h(brb.d6, saveToGallerySettingsActivity.getResourceProvider(), wdcVar2);
                wdcVar = wdcVar2;
                view = wdcVar;
                break;
            case 10:
                wdcVar = new kfa(viewGroup.getContext(), (mk9) null);
                view = wdcVar;
                break;
        }
        return ow6.h(view, view, -1, -2);
    }
}
