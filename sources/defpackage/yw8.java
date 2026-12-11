package defpackage;

import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class yw8 implements xkc {
    public final byte a;
    public final ProfileActivity b;

    public yw8(ProfileActivity profileActivity, byte b) {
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
                if (view instanceof ltb) {
                    ltb ltbVar = (ltb) view;
                    ltbVar.a.setLoading(profileActivity.o5);
                    ltbVar.b.setLoading(profileActivity.o5);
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
                if (view2 instanceof yk5) {
                    ((yk5) view2).setTextColor(jwb.w0(jwb.L6, profileActivity.A0));
                } else if (view2 instanceof ltb) {
                    ((ltb) view2).updateColors();
                } else if (view2 instanceof btb) {
                    ((btb) view2).updateColors();
                } else if (view2 instanceof t1) {
                    ((t1) view2).updateColors();
                } else if (view2 instanceof cw7) {
                    ((cw7) view2).getCheckBox().invalidate();
                } else if (view2 instanceof k29) {
                    k29 k29Var = (k29) view2;
                    cl2 cl2Var = k29Var.r;
                    int M = am.M(8.0f);
                    int i = jwb.o6;
                    ez8 ez8Var = k29Var.a;
                    int r1 = jwb.r1(0.1f, jwb.w0(i, ez8Var));
                    int r12 = jwb.r1(0.22f, jwb.w0(i, ez8Var));
                    cl2Var.setBackground(jwb.i0(M, M, M, M, r1, r12, r12));
                    cl2Var.setTextColor(jwb.w0(i, ez8Var));
                } else if (view2 instanceof u09) {
                    ((u09) view2).updateColors();
                }
                uz8 uz8Var = profileActivity.d;
                profileActivity.a.getClass();
                uz8Var.d(RecyclerView.S(view2));
                profileActivity.d.getClass();
                return;
            default:
                RectF rectF4 = ProfileActivity.s7;
                profileActivity.getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add((TLRPC.InputStickerSet) obj);
                profileActivity.showDialog(new w04(profileActivity, profileActivity.getParentActivity(), profileActivity.A0, arrayList));
                return;
        }
    }
}
