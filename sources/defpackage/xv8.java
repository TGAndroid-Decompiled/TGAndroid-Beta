package defpackage;

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class xv8 implements fkc {
    public final byte a;
    public final ProfileActivity b;

    public xv8(ProfileActivity profileActivity, byte b) {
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
                RectF rectF = ProfileActivity.a7;
                if (view instanceof nsb) {
                    nsb nsbVar = (nsb) view;
                    nsbVar.a.setLoading(profileActivity.o5);
                    nsbVar.b.setLoading(profileActivity.o5);
                    return;
                }
                return;
            case 1:
                RectF rectF2 = ProfileActivity.a7;
                profileActivity.w2((Boolean) obj);
                return;
            case 2:
                View view2 = (View) obj;
                RectF rectF3 = ProfileActivity.a7;
                if (view2 instanceof pj5) {
                    ((pj5) view2).setTextColor(lvb.v0(lvb.L6, profileActivity.A0));
                } else if (view2 instanceof nsb) {
                    ((nsb) view2).updateColors();
                } else if (view2 instanceof dsb) {
                    ((dsb) view2).updateColors();
                } else if (view2 instanceof t1) {
                    ((t1) view2).updateColors();
                } else if (view2 instanceof cv7) {
                    ((cv7) view2).getCheckBox().invalidate();
                } else if (view2 instanceof d19) {
                    d19 d19Var = (d19) view2;
                    tk2 tk2Var = d19Var.r;
                    int M = pl.M(8.0f);
                    int i = lvb.o6;
                    hvb hvbVar = d19Var.a;
                    int p1 = lvb.p1(0.1f, lvb.v0(i, hvbVar));
                    int p12 = lvb.p1(0.22f, lvb.v0(i, hvbVar));
                    tk2Var.setBackground(lvb.i0(M, M, M, M, p1, p12, p12));
                    tk2Var.setTextColor(lvb.v0(i, hvbVar));
                } else if (view2 instanceof mz8) {
                    ((mz8) view2).updateColors();
                }
                my8 my8Var = profileActivity.d;
                profileActivity.a.getClass();
                my8Var.d(RecyclerView.S(view2));
                profileActivity.d.getClass();
                return;
            default:
                RectF rectF4 = ProfileActivity.a7;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((TLRPC.InputStickerSet) obj);
                profileActivity.showDialog(new p04(profileActivity, profileActivity.getParentActivity(), profileActivity.A0, arrayList));
                return;
        }
    }
}
