package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Process;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.ui.Components.UndoView;
public final class xi3 implements bc9, cc9, kj4, nd, b25, lw7, c25, gka, pb9 {
    public final byte a;
    public final sl3 b;

    public xi3(sl3 sl3Var, byte b) {
        this.a = b;
        this.b = sl3Var;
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
        sl3 sl3Var = this.b;
        sl3Var.R = true;
        sl3Var.fragmentView.invalidate();
    }

    public final void f(int i) {
        ak3 ak3Var = this.b.D1;
        if (ak3Var == null) {
            return;
        }
        if (i == 0) {
            ak3Var.Q0(true);
        } else {
            ak3Var.m2(true, false);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xi3.h(float, float, int, android.view.View):void");
    }

    public final void i(boolean z, ArrayList arrayList, ArrayList arrayList2, boolean z2) {
        this.b.t5(z, arrayList, arrayList2, z2, true);
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        sl3 sl3Var = this.b;
        switch (b) {
            case 5:
                sl3Var.g4();
                return;
            case 6:
            case 7:
            default:
                sl3Var.getMessagesController().g2();
                sl3Var.A3(false);
                return;
            case 8:
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setPackage("com.miui.securitycenter");
                intent.putExtra("extra_package_uid", Process.myUid());
                intent.putExtra("extra_pkgname", a.b.getPackageName());
                try {
                    try {
                        sl3Var.getParentActivity().startActivity(intent);
                        return;
                    } catch (Exception unused) {
                        Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                        sl3Var.getParentActivity().startActivity(intent2);
                        return;
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 9:
                Intent intent3 = new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT");
                intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                try {
                    sl3Var.getParentActivity().startActivity(intent3);
                    return;
                } catch (Exception e2) {
                    ve4.g(e2, true);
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
        sl3 sl3Var = this.b;
        sl3Var.w.j(d9dVar);
        gu5 I0 = pl.I0(d9dVar, false);
        sl3Var.l4 = I0.b;
        sl3Var.m4 = I0.d;
        int i = d9dVar.a.f(8).d;
        if (sl3Var.n4 != i) {
            sl3Var.n4 = i;
            sl3Var.fragmentView.requestLayout();
        }
        sl3Var.G0.setPadding(0, sl3Var.l4, 0, 0);
        sl3Var.u5();
        for (UndoView undoView : sl3Var.z0) {
            if (undoView != null) {
                int i2 = sl3Var.m4 + sl3Var.o4;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) undoView.getLayoutParams();
                if (marginLayoutParams != null && marginLayoutParams.bottomMargin != i2) {
                    marginLayoutParams.bottomMargin = i2;
                    undoView.setLayoutParams(marginLayoutParams);
                }
            }
        }
        kk3 kk3Var = sl3Var.H3;
        if (kk3Var != null) {
            knc.b(kk3Var, d9dVar);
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
