package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.Components.r;
public final class wgb extends k38 {
    public final Context c;
    public final smb d;
    public final s83 e;
    public final imb f;

    public wgb(imb imbVar, Context context, smb smbVar, s83 s83Var) {
        this.f = imbVar;
        this.c = context;
        this.d = smbVar;
        this.e = s83Var;
    }

    @Override
    public final void a(rsc rscVar, Object obj) {
        FrameLayout frameLayout = (FrameLayout) obj;
        rscVar.removeView(frameLayout);
        hf8 hf8Var = (hf8) frameLayout.getChildAt(0);
        bm.E2(hf8Var);
        this.f.Q0.add(hf8Var);
    }

    @Override
    public final int b() {
        imb imbVar = this.f;
        ArrayList arrayList = imbVar.y0;
        if (arrayList != null) {
            return arrayList.size();
        }
        return imbVar.B0.size();
    }

    @Override
    public final Object e(rsc rscVar, int i) {
        hf8 vgbVar;
        long B0;
        Context context = this.c;
        imb imbVar = this.f;
        xgb xgbVar = new xgb(imbVar, context);
        ArrayList arrayList = imbVar.Q0;
        boolean isEmpty = arrayList.isEmpty();
        smb smbVar = this.d;
        if (!isEmpty) {
            vgbVar = (hf8) arrayList.remove(0);
            vgbVar.P0.a.getImageReceiver().v0(true, true);
            if (vgbVar.F1 != null) {
                vgbVar.C1.y1();
                vgbVar.C1.setAlpha(1.0f - vgbVar.E3);
            }
            md9 md9Var = vgbVar.G1;
            if (md9Var != null) {
                md9Var.k();
            }
            md9 md9Var2 = vgbVar.S2;
            if (md9Var2 != null) {
                md9Var2.k();
            }
            r rVar = vgbVar.k2;
            if (rVar != null) {
                bm.E2(rVar);
                vgbVar.k2.m();
                vgbVar.k2 = null;
            }
            vgbVar.setActive(false);
            vgbVar.setIsVisible(false);
            vgbVar.m2 = false;
            vgbVar.p2.e(false, 0.0f);
            vgbVar.M0 = null;
            vgbVar.J2 = false;
            vgbVar.Z();
        } else {
            vgbVar = new vgb(this, this.c, smbVar, imbVar.I0, this.e);
        }
        xgbVar.a = vgbVar;
        vgbVar.setAccount(imbVar.z0);
        vgbVar.setDelegate(imbVar.C0);
        vgbVar.setLongpressed(smbVar.a1);
        xgbVar.setTag(Integer.valueOf(i));
        ArrayList arrayList2 = imbVar.y0;
        if (arrayList2 != null) {
            if (smbVar.R0) {
                i = (arrayList2.size() - 1) - i;
            }
            ArrayList arrayList3 = (ArrayList) arrayList2.get(i);
            xgbVar.c = arrayList3;
            xfb xfbVar = smbVar.O0;
            if (!(xfbVar instanceof sfb) && !(xfbVar instanceof zfb)) {
                xgbVar.b = imbVar.x0;
            } else {
                db7 f = xfbVar.f(((Integer) arrayList3.get(0)).intValue());
                if (f == null) {
                    B0 = imbVar.x0;
                } else {
                    B0 = db7.B0(f.k);
                }
                xgbVar.b = B0;
            }
        } else {
            xgbVar.c = null;
            xgbVar.b = ((Long) imbVar.B0.get(i)).longValue();
        }
        xgbVar.addView(vgbVar);
        vgbVar.requestLayout();
        rscVar.addView(xgbVar);
        return xgbVar;
    }

    @Override
    public final boolean f(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }
}
