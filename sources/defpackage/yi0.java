package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;
public final class yi0 implements fv5 {
    public final byte a;
    public final Object b;
    public final Object c;

    public yi0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override
    public final void a(txb txbVar, RectF rectF) {
        byte b = this.a;
        txbVar.b = true;
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        RectF rectF2;
        float f;
        float f2;
        RectF rectF3 = rectF;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                tfa tfaVar = (tfa) obj2;
                un0.a(tfaVar, canvas, rectF3, tfaVar, (FrameLayout) obj);
                return;
            case 1:
                un9 un9Var = (un9) obj2;
                un0.a(un9Var, canvas, rectF3, un9Var, (FrameLayout) obj);
                return;
            case 2:
                ((vv0) obj2).f.d(canvas, rectF3, (gf) obj);
                return;
            case 3:
                ((ba1) obj2).f0.d(canvas, rectF3, (wg0) obj);
                return;
            case 4:
                de3 de3Var = (de3) obj2;
                b6 b6Var = (b6) obj;
                int childCount = de3Var.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = de3Var.a.getChildAt(i);
                    if (childAt instanceof un9) {
                        un9 un9Var2 = (un9) childAt;
                        un0.a(un9Var2, canvas, rectF3, un9Var2, b6Var);
                    }
                }
                return;
            case 5:
                ((br5) obj2).n.x(canvas, rectF3, (FrameLayout) obj);
                return;
            case 6:
                ((qz6) obj2).V.x(canvas, rectF3, (ff6) obj);
                return;
            case 7:
                o08 o08Var = (o08) obj2;
                ff6 ff6Var = (ff6) obj;
                k08[] k08VarArr = o08Var.b;
                int length = k08VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    k08 k08Var = k08VarArr[i2];
                    j08 j08Var = k08Var.h;
                    if (j08Var != null && j08Var.K && j08Var.getVisibility() == 0 && j08Var.getAlpha() > 0.0f) {
                        float alpha = j08Var.getAlpha();
                        if (k08Var != k08VarArr[2]) {
                            if (o08Var.x.getVisibility() == 0 && o08Var.x.getAlpha() > 0.0f) {
                                alpha *= o08Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        un0.b(j08Var, canvas, rectF2, j08Var, ff6Var, (int) (Math.min(1.0f, alpha) * 255.0f));
                        i2++;
                        rectF3 = rectF2;
                    }
                    rectF2 = rectF3;
                    i2++;
                    rectF3 = rectF2;
                }
                return;
            case 8:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                e3d e3dVar = (e3d) obj;
                RectF rectF4 = ProfileActivity.o7;
                Paint paint = profileActivity.i7;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                g69 g69Var = profileActivity.R;
                if (g69Var != null && g69Var.getParent() == profileActivity.a) {
                    f = profileActivity.i6;
                } else {
                    f = 0.0f;
                }
                int i3 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i3 < 0) {
                    u89 u89Var = profileActivity.g1;
                    RectF rectF5 = ProfileActivity.o7;
                    if (r4d.c(u89Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        un0.a(new ud0(profileActivity, (byte) 9), canvas, rectF3, profileActivity.g1, viewGroup);
                    }
                    i69 i69Var = profileActivity.a;
                    Objects.requireNonNull(i69Var);
                    un0.a(new ud0(i69Var, (byte) 10), canvas, rectF3, profileActivity.a, viewGroup);
                    e3dVar.e(canvas, rectF3);
                }
                if (f > 0.0f) {
                    if (i3 < 0) {
                        f2 = profileActivity.R.getY() + profileActivity.a.getY();
                    } else {
                        f2 = Float.MAX_VALUE;
                    }
                    paint.setColor(d7c.u0(d7c.U6, profileActivity.D0));
                    paint.setAlpha((int) (f * 255.0f));
                    canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, f2), paint);
                }
                profileActivity.R.x(canvas, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.x0, canvas, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.r0, canvas, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.q0, canvas, rectF3, viewGroup);
                return;
            case 9:
                ((eib) obj2).Y.d(canvas, rectF3, (zgb) obj);
                return;
            case 10:
                ((x0c) obj2).Y.d(canvas, rectF3, (zgb) obj);
                return;
            case 11:
                kgd kgdVar = (kgd) obj2;
                un0.a(new ud0(kgdVar, (byte) 14), canvas, rectF3, kgdVar.w, (FrameLayout) obj);
                return;
            default:
                ahd ahdVar = (ahd) obj2;
                un0.a(new ud0(ahdVar, (byte) 15), canvas, rectF3, ahdVar.r, (FrameLayout) obj);
                return;
        }
    }
}
