package defpackage;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class zpa extends gf9 {
    public final Context c;
    public final kra d;

    public zpa(kra kraVar, Context context) {
        this.d = kraVar;
        this.c = context;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        zqa[] zqaVarArr = this.d.w1;
        if (zqaVarArr[5].a.size() == 0 && !zqaVarArr[5].g) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        zqa[] zqaVarArr = this.d.w1;
        if (zqaVarArr[5].a.size() == 0 && !zqaVarArr[5].g) {
            return 1;
        }
        return zqaVarArr[5].a.size();
    }

    @Override
    public final long c(int i) {
        return i;
    }

    @Override
    public final int d(int i) {
        zqa[] zqaVarArr = this.d.w1;
        if (zqaVarArr[5].a.size() == 0 && !zqaVarArr[5].g) {
            return 11;
        }
        return 12;
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        char c;
        if (ig9Var.f == 12) {
            kra kraVar = this.d;
            pa7 pa7Var = (pa7) kraVar.w1[5].a.get(i);
            TLRPC.Document F0 = pa7Var.F0();
            if (F0 != null) {
                View view = ig9Var.a;
                if (view instanceof cz2) {
                    cz2 cz2Var = (cz2) view;
                    cz2Var.d(pa7Var.k.date, pa7Var, F0);
                    boolean z = false;
                    if (kraVar.F1) {
                        SparseArray[] sparseArrayArr = kraVar.c1;
                        if (pa7.B0(pa7Var.k) == kraVar.m1) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        if (sparseArrayArr[c].indexOfKey(pa7Var.f1()) >= 0) {
                            z = true;
                        }
                        cz2Var.c(z, !kraVar.e1);
                        return;
                    }
                    cz2Var.c(false, !kraVar.e1);
                }
            }
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        kra kraVar = this.d;
        iwb iwbVar = kraVar.I1;
        Context context = this.c;
        if (i == 11) {
            wi H = kra.H(5, kraVar.m1, iwbVar, context);
            H.setLayoutParams(new uf9(-1, -1));
            return new ig9(H);
        }
        cz2 cz2Var = new cz2(iwbVar, context, true);
        cz2Var.setCanPreviewGif(true);
        return new ig9(cz2Var);
    }

    @Override
    public final void y(ig9 ig9Var) {
        View view = ig9Var.a;
        if (view instanceof cz2) {
            ImageReceiver photoImage = ((cz2) view).getPhotoImage();
            if (this.d.n0[0].F == 5) {
                photoImage.u0 = true;
                photoImage.w0(false);
                return;
            }
            photoImage.u0 = false;
            photoImage.x0();
        }
    }
}
