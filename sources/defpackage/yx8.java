package defpackage;

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class yx8 implements qmc {
    public final byte a;
    public final ProfileActivity b;

    public yx8(ProfileActivity profileActivity, byte b) {
        this.a = b;
        this.b = profileActivity;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ProfileActivity profileActivity = this.b;
        switch (b) {
            case 0:
                View view = (View) obj;
                RectF rectF = ProfileActivity.s7;
                if (view instanceof zub) {
                    zub zubVar = (zub) view;
                    zubVar.a.setLoading(profileActivity.o5);
                    zubVar.b.setLoading(profileActivity.o5);
                    return;
                }
                return;
            case 1:
                RectF rectF2 = ProfileActivity.s7;
                profileActivity.H2((Boolean) obj);
                return;
            case 2:
                View view2 = (View) obj;
                RectF rectF3 = ProfileActivity.s7;
                if (view2 instanceof tl5) {
                    ((tl5) view2).setTextColor(vxb.u0(vxb.F6, profileActivity.A0));
                } else if (view2 instanceof zub) {
                    ((zub) view2).updateColors();
                } else if (view2 instanceof pub) {
                    ((pub) view2).updateColors();
                } else if (view2 instanceof t1) {
                    ((t1) view2).updateColors();
                } else if (view2 instanceof zw7) {
                    ((zw7) view2).getCheckBox().invalidate();
                } else if (view2 instanceof n39) {
                    n39 n39Var = (n39) view2;
                    ol2 ol2Var = n39Var.r;
                    int M = bm.M(8.0f);
                    int i = vxb.i6;
                    f09 f09Var = n39Var.a;
                    int p1 = vxb.p1(0.1f, vxb.u0(i, f09Var));
                    int p12 = vxb.p1(0.22f, vxb.u0(i, f09Var));
                    ol2Var.setBackground(vxb.g0(M, M, M, M, p1, p12, p12));
                    ol2Var.setTextColor(vxb.u0(i, f09Var));
                } else if (view2 instanceof w19) {
                    ((w19) view2).updateColors();
                }
                v09 v09Var = profileActivity.d;
                profileActivity.a.getClass();
                v09Var.d(RecyclerView.T(view2));
                profileActivity.d.getClass();
                return;
            default:
                RectF rectF4 = ProfileActivity.s7;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((TLRPC.InputStickerSet) obj);
                profileActivity.showDialog(new j14(profileActivity, profileActivity.getParentActivity(), profileActivity.A0, arrayList));
                return;
        }
    }
}
