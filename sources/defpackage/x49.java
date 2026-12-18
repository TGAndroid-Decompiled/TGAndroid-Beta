package defpackage;

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class x49 implements yvc {
    public final byte a;
    public final ProfileActivity b;

    public x49(ProfileActivity profileActivity, byte b) {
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
                RectF rectF = ProfileActivity.v7;
                if (view instanceof l3c) {
                    l3c l3cVar = (l3c) view;
                    l3cVar.a.setLoading(profileActivity.r5);
                    l3cVar.b.setLoading(profileActivity.r5);
                    return;
                }
                return;
            case 1:
                RectF rectF2 = ProfileActivity.v7;
                profileActivity.O2((Boolean) obj);
                return;
            case 2:
                View view2 = (View) obj;
                RectF rectF3 = ProfileActivity.v7;
                if (view2 instanceof qq5) {
                    ((qq5) view2).setTextColor(j6c.u0(j6c.F6, profileActivity.D0));
                } else if (view2 instanceof l3c) {
                    ((l3c) view2).updateColors();
                } else if (view2 instanceof b3c) {
                    ((b3c) view2).updateColors();
                } else if (view2 instanceof s1) {
                    ((s1) view2).updateColors();
                } else if (view2 instanceof g38) {
                    ((g38) view2).getCheckBox().invalidate();
                } else if (view2 instanceof la9) {
                    la9 la9Var = (la9) view2;
                    rm2 rm2Var = la9Var.r;
                    int M = cm.M(8.0f);
                    int i = j6c.i6;
                    e79 e79Var = la9Var.a;
                    int p1 = j6c.p1(0.1f, j6c.u0(i, e79Var));
                    int p12 = j6c.p1(0.22f, j6c.u0(i, e79Var));
                    rm2Var.setBackground(j6c.g0(M, M, M, M, p1, p12, p12));
                    rm2Var.setTextColor(j6c.u0(i, e79Var));
                } else if (view2 instanceof u89) {
                    ((u89) view2).updateColors();
                }
                s79 s79Var = profileActivity.d;
                profileActivity.a.getClass();
                s79Var.d(RecyclerView.U(view2));
                profileActivity.d.getClass();
                return;
            default:
                RectF rectF4 = ProfileActivity.v7;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((TLRPC.InputStickerSet) obj);
                profileActivity.showDialog(new h44(profileActivity, profileActivity.getParentActivity(), profileActivity.D0, arrayList));
                return;
        }
    }
}
