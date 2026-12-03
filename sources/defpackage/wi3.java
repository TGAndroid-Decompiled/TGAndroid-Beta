package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.Components.UndoView;
public final class wi3 implements ac9, bc9, jj4, md, z15, kw7, a25, fka, ob9 {
    public final byte a;
    public final rl3 b;

    public wi3(rl3 rl3Var, byte b) {
        this.a = b;
        this.b = rl3Var;
    }

    @Override
    public final void J(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override
    public final boolean c(int i, View view) {
        this.b.N3(i);
        return false;
    }

    @Override
    public final void e() {
        rl3 rl3Var = this.b;
        rl3Var.R = true;
        rl3Var.fragmentView.invalidate();
    }

    public final void f(int i) {
        zj3 zj3Var = this.b.D1;
        if (zj3Var == null) {
            return;
        }
        if (i == 0) {
            zj3Var.R0(true);
        } else {
            zj3Var.n2(true, false);
        }
    }

    @Override
    public final boolean f0(View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final int g() {
        return this.b.getThemedColor(wtb.d6);
    }

    @Override
    public final void h(float r5, float r6, int r7, android.view.View r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wi3.h(float, float, int, android.view.View):void");
    }

    public final void i(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.t5(z, arrayList, arrayList2, z2, true);
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        rl3 rl3Var = this.b;
        switch (b) {
            case 5:
                rl3Var.g4();
                return;
            case 6:
            case 7:
            default:
                rl3Var.getMessagesController().g2();
                rl3Var.A3(false);
                return;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        rl3Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        rl3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    rl3Var.getParentActivity().startActivity(intent3);
                    return;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
        }
    }

    @Override
    public final void o(int i) {
        this.b.D3(i);
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        UndoView[] undoViewArr;
        rl3 rl3Var = this.b;
        rl3Var.w.j(d9dVar);
        eu5 I0 = ol.I0(d9dVar, false);
        rl3Var.l4 = I0.b;
        rl3Var.m4 = I0.d;
        int i = d9dVar.a.f(8).d;
        if (rl3Var.n4 != i) {
            rl3Var.n4 = i;
            rl3Var.fragmentView.requestLayout();
        }
        rl3Var.G0.setPadding(0, rl3Var.l4, 0, 0);
        rl3Var.u5();
        for (UndoView undoView : rl3Var.z0) {
            if (undoView != null) {
                int i2 = rl3Var.m4 + rl3Var.o4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        jk3 jk3Var = rl3Var.H3;
        if (jk3Var != null) {
            jnc.b(jk3Var, d9dVar);
        }
        return d9d.b;
    }

    private final void a(View view, float f, float f2) {
    }

    private final void b(View view, float f, float f2) {
    }

    private final void d(View view, float f, float f2) {
    }
}
