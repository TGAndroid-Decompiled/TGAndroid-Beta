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
public final class zaa extends oa {
    public final SaveToGallerySettingsActivity d;

    public zaa(SaveToGallerySettingsActivity saveToGallerySettingsActivity) {
        this.d = saveToGallerySettingsActivity;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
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
        return ((aba) this.d.s.get(i)).a;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        String str;
        View view = pp9Var.a;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        ArrayList arrayList = saveToGallerySettingsActivity.s;
        boolean z = false;
        if (((aba) arrayList.get(i)).a == 1) {
            hod hodVar = (hod) view;
            if (saveToGallerySettingsActivity.w.size() > 0) {
                z = true;
            }
            hodVar.setNeedDivider(z);
        } else if (((aba) arrayList.get(i)).a == 6) {
            lod lodVar = (lod) view;
            dba k0 = saveToGallerySettingsActivity.k0();
            if (i == saveToGallerySettingsActivity.e) {
                lodVar.f(qo6.M0(2131745482, null), k0.a, true);
                int i2 = ord.Uj;
                lodVar.c(saveToGallerySettingsActivity.getThemedColor(i2), 2131232153);
                saveToGallerySettingsActivity.j0(lodVar, i2);
                return;
            }
            lodVar.f(qo6.M0(2131745475, null), k0.b, false);
            int i3 = ord.Rj;
            lodVar.c(saveToGallerySettingsActivity.getThemedColor(i3), 2131232156);
            saveToGallerySettingsActivity.j0(lodVar, i3);
        } else if (((aba) arrayList.get(i)).a == 7) {
            xod xodVar = (xod) view;
            if (i == saveToGallerySettingsActivity.h) {
                long j = saveToGallerySettingsActivity.k0().c;
                if (saveToGallerySettingsActivity.c != null) {
                    xodVar.setText(qo6.a0("SaveToGalleryVideoHintCurrent", null, 2131745478, new Object[0]));
                    return;
                }
                int i4 = saveToGallerySettingsActivity.a;
                if (i4 == 1) {
                    xodVar.setText(qo6.a0("SaveToGalleryVideoHintUser", null, 2131745476, new Object[0]));
                    return;
                } else if (i4 == 4) {
                    xodVar.setText(qo6.a0("SaveToGalleryVideoHintChannels", null, 2131745479, new Object[0]));
                    return;
                } else if (i4 == 2) {
                    xodVar.setText(qo6.a0("SaveToGalleryVideoHintGroup", null, 2131745477, new Object[0]));
                    return;
                } else {
                    return;
                }
            }
            xodVar.setText(((aba) arrayList.get(i)).d);
        } else if (((aba) arrayList.get(i)).a == 5) {
            ((or5) view).setText(((aba) arrayList.get(i)).d);
        } else if (((aba) arrayList.get(i)).a == 2) {
            jfe jfeVar = (jfe) view;
            cba cbaVar = ((aba) arrayList.get(i)).c;
            TLObject f2 = saveToGallerySettingsActivity.getMessagesController().f2(cbaVar.d);
            if (f2 instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) f2;
                if (user.self) {
                    str = qo6.M0(2131745463, null);
                } else {
                    str = b03.m(0, user.first_name, user.last_name);
                }
            } else if (f2 instanceof TLRPC.Chat) {
                str = ((TLRPC.Chat) f2).title;
            } else {
                str = null;
            }
            jfeVar.setSelfAsSavedMessages(true);
            StringBuilder sb = new StringBuilder();
            if (cbaVar.a()) {
                if (cbaVar.a) {
                    sb.append(qo6.M0(2131745482, null));
                }
                if (cbaVar.b) {
                    if (sb.length() != 0) {
                        sb.append(", ");
                    }
                    long j2 = cbaVar.c;
                    if (j2 > 0 && j2 < 4194304000L) {
                        sb.append(qo6.a0("SaveToGalleryVideosUpTo", null, 2131745474, an.j0(j2, true, false)));
                    } else {
                        sb.append(qo6.a0("SaveToGalleryVideos", null, 2131745475, new Object[0]));
                    }
                }
            } else {
                sb.append(qo6.M0(2131745483, null));
            }
            if (i == arrayList.size() - 1 || ((aba) arrayList.get(i + 1)).a == 2) {
                z = true;
            }
            jfeVar.d(f2, str, sb, z);
        }
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        float f;
        int i2;
        TLObject O0;
        int i3;
        ife ifeVar;
        SaveToGallerySettingsActivity saveToGallerySettingsActivity = this.d;
        View view = null;
        switch (i) {
            case 1:
                hod hodVar = new hod(viewGroup.getContext());
                hodVar.o(2131232114, qo6.M0(2131747488, null), true);
                hodVar.g(ord.p6, ord.o6);
                qsd.h(ord.X5, null, hodVar);
                view = hodVar;
                break;
            case 2:
                View jfeVar = new jfe(4, 0, null, viewGroup.getContext(), false, false);
                qsd.h(ord.X5, null, jfeVar);
                view = jfeVar;
                break;
            case 3:
                ifeVar = new iva(viewGroup.getContext(), (de9) null);
                view = ifeVar;
                break;
            case 4:
                hod hodVar2 = new hod(viewGroup.getContext());
                hodVar2.k(qo6.M0(2131747480, null), false);
                hodVar2.g(-1, ord.j7);
                qsd.h(ord.X5, null, hodVar2);
                ifeVar = hodVar2;
                view = ifeVar;
                break;
            case 5:
                View or5Var = new or5(viewGroup.getContext());
                qsd.h(ord.X5, null, or5Var);
                ifeVar = or5Var;
                view = ifeVar;
                break;
            case 6:
                View lodVar = new lod(viewGroup.getContext());
                qsd.h(ord.X5, null, lodVar);
                ifeVar = lodVar;
                view = ifeVar;
                break;
            case 7:
                view = new xod(viewGroup.getContext());
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(saveToGallerySettingsActivity.getParentActivity());
                linearLayout.setOrientation(1);
                vga vgaVar = new vga(saveToGallerySettingsActivity.getParentActivity());
                FrameLayout frameLayout = new FrameLayout(saveToGallerySettingsActivity.getParentActivity());
                bba bbaVar = new bba(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                bbaVar.setTextSize(an.M(13.0f));
                bbaVar.setText(an.j0(524288L, true, false));
                frameLayout.addView(bbaVar, tzg.e(-2, -2, 83));
                bba bbaVar2 = new bba(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                bbaVar2.setTextSize(an.M(13.0f));
                frameLayout.addView(bbaVar2, tzg.e(-2, -2, 81));
                bba bbaVar3 = new bba(saveToGallerySettingsActivity, saveToGallerySettingsActivity.getParentActivity());
                bbaVar3.setTextSize(an.M(13.0f));
                long j = 4194304000L;
                bbaVar3.setText(an.j0(4194304000L, true, false));
                frameLayout.addView(bbaVar3, tzg.e(-2, -2, 85));
                linearLayout.addView(frameLayout, tzg.t(-1, 20, 0, 21, 10, 21, 0));
                linearLayout.addView(vgaVar, tzg.t(-1, 38, 0, 5, 0, 5, 4));
                long j2 = saveToGallerySettingsActivity.k0().c;
                if (j2 >= 0 && j2 <= 4194304000L) {
                    j = j2;
                }
                vgaVar.setReportChanges(true);
                vgaVar.setDelegate(new jq2((byte) 14, this, vgaVar, bbaVar, bbaVar2, bbaVar3, false));
                if (((float) j) > 7.340032E7f) {
                    f = w50.B((float) (j - 104857600), 4.0894464E9f, 0.3f, 0.7f);
                } else {
                    f = (((float) (j - 524288)) / 1.0433331E8f) * 0.7f;
                }
                vgaVar.setProgress(f);
                vgaVar.y.o(false, vgaVar.getProgress());
                qsd.h(ord.X5, null, linearLayout);
                view = linearLayout;
                break;
            case 9:
                ife ifeVar2 = new ife(saveToGallerySettingsActivity.getParentActivity(), saveToGallerySettingsActivity.getResourceProvider());
                if (dm3.D(saveToGallerySettingsActivity.b)) {
                    i3 = ((e) saveToGallerySettingsActivity).currentAccount;
                    O0 = kq7.w1(i3).b2(Long.valueOf(saveToGallerySettingsActivity.b));
                } else {
                    i2 = ((e) saveToGallerySettingsActivity).currentAccount;
                    O0 = kq7.w1(i2).O0(Long.valueOf(-saveToGallerySettingsActivity.b));
                }
                ifeVar2.a(null, O0);
                qsd.h(ord.X5, saveToGallerySettingsActivity.getResourceProvider(), ifeVar2);
                ifeVar = ifeVar2;
                view = ifeVar;
                break;
            case 10:
                ifeVar = new iva(viewGroup.getContext(), (de9) null);
                view = ifeVar;
                break;
        }
        return qz6.h(view, view, -1, -2);
    }
}
